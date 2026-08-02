package org.example.logmates.web;

import org.example.logmates.model.*;
import org.example.logmates.repo.*;
import org.example.logmates.service.LogmatesService;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
public class ApiController {

    private final LogmatesService service;
    private final CompanyProfileRepository companyRepo;
    private final EmployeeRepository employeeRepo;
    private final VendorRepository vendorRepo;
    private final CardHistoryRepository historyRepo;
    private final PaymentRepository paymentRepo;
    private final StatutoryRepository statutoryRepo;
    private final IdCategoryRepository categoryRepo;

    public ApiController(LogmatesService service, CompanyProfileRepository companyRepo,
                         EmployeeRepository employeeRepo, VendorRepository vendorRepo,
                         CardHistoryRepository historyRepo, PaymentRepository paymentRepo,
                         StatutoryRepository statutoryRepo, IdCategoryRepository categoryRepo) {
        this.service = service;
        this.companyRepo = companyRepo;
        this.employeeRepo = employeeRepo;
        this.vendorRepo = vendorRepo;
        this.historyRepo = historyRepo;
        this.paymentRepo = paymentRepo;
        this.statutoryRepo = statutoryRepo;
        this.categoryRepo = categoryRepo;
    }

    // ---------- full state (loaded once by the UI) ----------
    @GetMapping("/state")
    public Map<String, Object> state() {
        service.bootstrapCategories();
        Map<String, Object> out = new LinkedHashMap<>();
        out.put("company", service.company());
        out.put("statutory", service.statutory());
        out.put("employees", employeeRepo.findAll(Sort.by("id")));
        out.put("vendors", vendorRepo.findAll(Sort.by("id")));
        out.put("cardHistory", historyRepo.findAllByOrderByAtDesc());
        out.put("payments", paymentRepo.findAll(Sort.by("id")));
        out.put("attendance", service.attendanceMap());
        List<IdCategory> cats = categoryRepo.findAll(Sort.by("id"));
        out.put("idPrefixes", cats.stream().map(IdCategory::getPrefix).toList());
        Map<String, Integer> counters = new LinkedHashMap<>();
        cats.forEach(c -> counters.put(c.getPrefix(), c.getCounter()));
        out.put("idCounters", counters);
        return out;
    }

    // ---------- company profile ----------
    @PostMapping("/company")
    public CompanyProfile saveCompany(@RequestBody CompanyProfile in) {
        CompanyProfile c = service.company();
        c.setName(in.getName());
        c.setTagline(in.getTagline());
        c.setLogo(in.getLogo());
        c.setLogo2(in.getLogo2());
        c.setAccent(in.getAccent());
        c.setSignatoryName(in.getSignatoryName());
        c.setSignature(in.getSignature());
        c.setOwnerPassword(in.getOwnerPassword());
        c.setViewerPassword(in.getViewerPassword());
        c.setProfileSet(in.isProfileSet());
        return companyRepo.save(c);
    }

    // ---------- employees ----------
    @PostMapping("/employees")
    public Employee createEmployee(@RequestBody Employee in, @RequestParam String prefix) {
        in.setId(null);
        in.setIdNo(service.consumeIdFor(prefix));
        Employee saved = employeeRepo.save(in);
        service.logHistory(saved, "Created");
        return saved;
    }

    @PutMapping("/employees/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable Long id, @RequestBody Employee in) {
        return employeeRepo.findById(id).map(e -> {
            e.setName(in.getName());
            e.setTitle(in.getTitle());
            e.setEmail(in.getEmail());
            e.setPhone(in.getPhone());
            e.setMobile(in.getMobile());
            e.setJoiningRaw(in.getJoiningRaw());
            e.setPhoto(in.getPhoto());
            e.setEsicNo(in.getEsicNo());
            e.setUan(in.getUan());
            e.setWage(in.getWage());
            e.setInRegister(in.isInRegister());
            Employee saved = employeeRepo.save(e);
            service.logHistory(saved, "Updated");
            return ResponseEntity.ok(saved);
        }).orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("/employees/{id}/register")
    public ResponseEntity<Employee> setRegister(@PathVariable Long id, @RequestParam boolean inRegister) {
        return employeeRepo.findById(id).map(e -> {
            e.setInRegister(inRegister);
            return ResponseEntity.ok(employeeRepo.save(e));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/employees/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        return employeeRepo.findById(id).map(e -> {
            service.logHistory(e, "Deleted");
            employeeRepo.delete(e);
            return ResponseEntity.noContent().<Void>build();
        }).orElse(ResponseEntity.notFound().build());
    }

    // ---------- vendors ----------
    @PostMapping("/vendors")
    public Vendor createVendor(@RequestBody Vendor in, @RequestParam String prefix) {
        in.setId(null);
        in.setIdNo(service.consumeIdFor(prefix));
        return vendorRepo.save(in);
    }

    @PutMapping("/vendors/{id}")
    public ResponseEntity<Vendor> updateVendor(@PathVariable Long id, @RequestBody Vendor in) {
        return vendorRepo.findById(id).map(v -> {
            v.setName(in.getName());
            v.setRole(in.getRole());
            v.setFirm(in.getFirm());
            v.setMobile(in.getMobile());
            v.setPhoto(in.getPhoto());
            return ResponseEntity.ok(vendorRepo.save(v));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/vendors/{id}")
    public ResponseEntity<Void> deleteVendor(@PathVariable Long id) {
        if (!vendorRepo.existsById(id)) return ResponseEntity.notFound().build();
        vendorRepo.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // ---------- attendance ----------
    public record AttendanceUpdate(String month, Long empId, Integer day, String status) {}

    @PostMapping("/attendance")
    public ResponseEntity<Void> setAttendance(@RequestBody AttendanceUpdate u) {
        service.setAttendance(u.month(), u.empId(), u.day(), u.status());
        return ResponseEntity.ok().build();
    }

    // ---------- payments ----------
    @PostMapping("/payments")
    public Payment createPayment(@RequestBody Payment in) {
        in.setId(null);
        return paymentRepo.save(in);
    }

    @DeleteMapping("/payments/{id}")
    public ResponseEntity<Void> deletePayment(@PathVariable Long id) {
        if (!paymentRepo.existsById(id)) return ResponseEntity.notFound().build();
        paymentRepo.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // ---------- statutory ----------
    @PostMapping("/statutory")
    public StatutorySettings saveStatutory(@RequestBody StatutorySettings in) {
        StatutorySettings s = service.statutory();
        s.setPfEmpRate(in.getPfEmpRate());
        s.setPfErRate(in.getPfErRate());
        s.setEsicEmpRate(in.getEsicEmpRate());
        s.setEsicErRate(in.getEsicErRate());
        return statutoryRepo.save(s);
    }

    // ---------- id categories ----------
    @PostMapping("/categories")
    public ResponseEntity<IdCategory> addCategory(@RequestBody Map<String, String> body) {
        IdCategory cat = service.ensurePrefix(body.get("prefix"));
        return cat == null ? ResponseEntity.badRequest().build() : ResponseEntity.ok(cat);
    }

    // ---------- sample data ----------
    @PostMapping("/sample-data")
    public Map<String, Object> sampleData() {
        int n = service.generateSampleData();
        return Map.of("created", n);
    }
}

