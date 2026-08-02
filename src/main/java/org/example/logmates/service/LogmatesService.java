package org.example.logmates.service;

import org.example.logmates.model.*;
import org.example.logmates.repo.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Service
public class LogmatesService {

    private final CompanyProfileRepository companyRepo;
    private final EmployeeRepository employeeRepo;
    private final VendorRepository vendorRepo;
    private final CardHistoryRepository historyRepo;
    private final AttendanceRepository attendanceRepo;
    private final PaymentRepository paymentRepo;
    private final StatutoryRepository statutoryRepo;
    private final IdCategoryRepository categoryRepo;

    public LogmatesService(CompanyProfileRepository companyRepo, EmployeeRepository employeeRepo,
                           VendorRepository vendorRepo, CardHistoryRepository historyRepo,
                           AttendanceRepository attendanceRepo, PaymentRepository paymentRepo,
                           StatutoryRepository statutoryRepo, IdCategoryRepository categoryRepo) {
        this.companyRepo = companyRepo;
        this.employeeRepo = employeeRepo;
        this.vendorRepo = vendorRepo;
        this.historyRepo = historyRepo;
        this.attendanceRepo = attendanceRepo;
        this.paymentRepo = paymentRepo;
        this.statutoryRepo = statutoryRepo;
        this.categoryRepo = categoryRepo;
    }

    // ---------- singletons ----------
    @Transactional
    public CompanyProfile company() {
        return companyRepo.findAll().stream().findFirst().orElseGet(() -> {
            CompanyProfile c = new CompanyProfile();
            c.setName("Your Company");
            c.setAccent("#1b3a6b");
            return companyRepo.save(c);
        });
    }

    @Transactional
    public StatutorySettings statutory() {
        return statutoryRepo.findAll().stream().findFirst()
                .orElseGet(() -> statutoryRepo.save(new StatutorySettings()));
    }

    // ---------- id categories ----------
    public static String sanitizePrefix(String word) {
        if (word == null) return "";
        String p = word.toUpperCase().replaceAll("[^A-Z0-9]+", "");
        return p.length() > 14 ? p.substring(0, 14) : p;
    }

    @Transactional
    public IdCategory ensurePrefix(String word) {
        String p = sanitizePrefix(word);
        if (p.isEmpty()) return null;
        return categoryRepo.findByPrefix(p).orElseGet(() -> categoryRepo.save(new IdCategory(p, 1)));
    }

    @Transactional
    public String consumeIdFor(String prefix) {
        IdCategory cat = ensurePrefix(prefix);
        if (cat == null) return "";
        String idNo = cat.getPrefix() + "-" + String.format("%04d", cat.getCounter());
        cat.setCounter(cat.getCounter() + 1);
        categoryRepo.save(cat);
        return idNo;
    }

    @Transactional
    public void bootstrapCategories() {
        ensurePrefix("STAFF");
        ensurePrefix("VENDOR");
    }

    // ---------- history ----------
    @Transactional
    public void logHistory(Employee emp, String action) {
        CardHistory h = new CardHistory();
        h.setEmpRef(emp.getId());
        h.setName(emp.getName());
        h.setTitle(emp.getTitle());
        h.setIdNo(emp.getIdNo());
        h.setAction(action);
        historyRepo.save(h);
    }

    // ---------- attendance ----------
    /** Returns nested map: { "yyyy-MM": { empId: { day: status } } } */
    public Map<String, Map<String, Map<String, String>>> attendanceMap() {
        Map<String, Map<String, Map<String, String>>> out = new LinkedHashMap<>();
        for (AttendanceEntry e : attendanceRepo.findAll()) {
            if (e.getStatus() == null || e.getStatus().isEmpty()) continue;
            out.computeIfAbsent(e.getMonth(), k -> new LinkedHashMap<>())
               .computeIfAbsent(String.valueOf(e.getEmployeeId()), k -> new LinkedHashMap<>())
               .put(String.valueOf(e.getDay()), e.getStatus());
        }
        return out;
    }

    @Transactional
    public void setAttendance(String month, Long employeeId, int day, String status) {
        AttendanceEntry entry = attendanceRepo.findByMonthAndEmployeeIdAndDay(month, employeeId, day)
                .orElseGet(() -> {
                    AttendanceEntry a = new AttendanceEntry();
                    a.setMonth(month);
                    a.setEmployeeId(employeeId);
                    a.setDay(day);
                    return a;
                });
        if (status == null || status.isEmpty()) {
            if (entry.getId() != null) attendanceRepo.delete(entry);
        } else {
            entry.setStatus(status);
            attendanceRepo.save(entry);
        }
    }

    // ---------- sample data ----------
    @Transactional
    public int generateSampleData() {
        CompanyProfile c = company();
        if (!c.isProfileSet() || "Your Company".equals(c.getName())) {
            c.setName("Ingoude Company");
            c.setTagline("Corporate Office");
            c.setProfileSet(true);
            companyRepo.save(c);
        }
        String[][] sample = {
            {"Jonathan Patterson","Project Manager","35000"}, {"Priya Sharma","HR Executive","28000"},
            {"Arjun Mehta","Site Supervisor","22000"}, {"Neha Kulkarni","Accountant","26000"},
            {"Rahul Verma","Store Keeper","18000"}, {"Sanjay Gupta","Electrician (In-house)","21000"},
            {"Anita Desai","Office Admin","19000"}, {"Vikram Singh","Safety Officer","24000"},
            {"Pooja Nair","Receptionist","16000"}, {"Karan Malhotra","IT Support","27000"},
            {"Deepa Iyer","Quality Inspector","23000"}, {"Ravi Chandran","Driver","17000"},
            {"Meera Pillai","Purchase Executive","25000"}, {"Suresh Babu","Maintenance Head","29000"},
            {"Kavita Rao","Front Office Manager","20000"}, {"Amitabh Sen","Warehouse Manager","26500"},
            {"Sneha Joshi","Marketing Executive","24500"}, {"Rohit Kapoor","Field Engineer","30000"},
            {"Divya Menon","Billing Executive","19500"}, {"Naveen Reddy","Logistics Coordinator","22500"},
            {"Shalini Bose","Data Entry Operator","15500"}, {"Manish Trivedi","Procurement Officer","25500"},
            {"Lakshmi Narayan","Compliance Officer","28500"}, {"Tarun Chawla","Facility Manager","23500"},
            {"Ritu Bhatia","Assistant HR Manager","27500"}
        };
        List<Employee> created = new ArrayList<>();
        for (int i = 0; i < sample.length; i++) {
            Employee e = new Employee();
            e.setIdNo(consumeIdFor("STAFF"));
            e.setName(sample[i][0]);
            e.setTitle(sample[i][1]);
            e.setWage(sample[i][2]);
            e.setEmail(sample[i][0].toLowerCase().replaceAll("\\s+", ".") + "@ingoude.com");
            e.setPhone("+91 22 4567 " + String.format("%04d", 8900 + i));
            e.setMobile("+91 98" + String.valueOf(70000000L + i * 11113L).substring(0, 8));
            LocalDate join = LocalDate.now().minusMonths((i % 24) + 1).withDayOfMonth(1 + (i % 27));
            e.setJoiningRaw(join.format(DateTimeFormatter.ISO_LOCAL_DATE));
            e.setEsicNo("31-00-" + String.format("%06d", 120000 + i) + "-000");
            e.setUan("10020030" + (1000 + i));
            e.setInRegister(true);
            employeeRepo.save(e);
            logHistory(e, "Created");
            created.add(e);
        }
        // attendance for today
        String ym = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM"));
        int today = LocalDate.now().getDayOfMonth();
        for (int i = 0; i < created.size(); i++) {
            String status = i % 6 == 0 ? "A" : (i % 9 == 0 ? "HD" : "P");
            setAttendance(ym, created.get(i).getId(), today, status);
        }
        // sample payments
        String todayISO = LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE);
        int[][] pays = {{0, 15000}, {3, 10000}, {7, 20000}, {12, 12000}};
        String[] modes = {"Bank Transfer", "Cash", "UPI", "Cheque"};
        String[] notes = {"Advance", "Advance", "Full salary", "Advance"};
        for (int i = 0; i < pays.length; i++) {
            Payment p = new Payment();
            p.setEmpId(created.get(pays[i][0]).getId());
            p.setDate(todayISO);
            p.setAmount(String.valueOf(pays[i][1]));
            p.setMode(modes[i]);
            p.setRemarks(notes[i]);
            paymentRepo.save(p);
        }
        return created.size();
    }
}

