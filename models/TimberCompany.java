package models;

import java.util.ArrayList;
import java.util.List;

import exceptions.EmptyRequestException;
import exceptions.InsufficientStockException;
import exceptions.InvalidLoginException;
import exceptions.JobNotFoundException;
import interfaces.CuttingStrategy;
import interfaces.TransportStrategy;

public class TimberCompany {
    private List<User> users;
    private List<ProductionJob> allJobs;
    private OperationsLogger logger;
    private int nextUserId;
    private int nextJobId;
    private int nextProductId;

    public TimberCompany() {
        users = new ArrayList<>();
        allJobs = new ArrayList<>();
        logger = new OperationsLogger();
        nextUserId = 1;
        nextJobId = 1;
        nextProductId = 1;
        loadSampleData();
    }

    private void loadSampleData() {
        Mill northMill = registerMill("nortmill", "pass123", "North Mill Co.", "Thessaloniki");
        Mill southMill = registerMill("southmill", "pass456", "South Mill Co.", "Kalamata");

        ForestWorker nikos = registerWorker("nikos", "pass789", " Nikos Papadopoulos", "CREW-A1");
        ForestWorker maria = registerWorker("maria", "passabc", "Maria Georgiou", "CREW-B2");

        users.add(maria);
        users.add(nikos);

        Admin admin = new Admin(nextUserId++, "admin", "admin123", "System Admin", allJobs, users, logger);

        users.add(admin);

        RawLog oakLog = new RawLog(nextProductId++, "Oak Raw Log - Premium", 320.00, 50, northMill, "Oak",
                "FSC-OAK-001", 6.0, 45.0, "Zone-North-12");

        RawLog pineLog = new RawLog(
                nextProductId++, "Scots Pine Log", 180.00, 120,
                northMill, "Pine", "FSC-PINE-002",
                4.5, 30.0, "Zone-North-07");

        ProcessedLumber oakPlank = new ProcessedLumber(
                nextProductId++, "Oak Structural Plank", 85.00, 200,
                northMill, "Oak", "PEFC-OAK-010",
                "50x200x3000 mm", "Planed", true);

        ProcessedLumber pineBeam = new ProcessedLumber(
                nextProductId++, "Pine Roof Beam", 60.00, 300,
                southMill, "Pine", "PEFC-PINE-011",
                "100x100x4000 mm", "Rough-sawn", false);

        EngineeredPanel plywood = new EngineeredPanel(
                nextProductId++, "Birch Plywood Sheet", 45.00, 500,
                southMill, "Birch", "CE-PLY-021",
                9, "Phenol-formaldehyde", 18.0);

        EngineeredPanel lvl = new EngineeredPanel(
                nextProductId++, "LVL Laminated Beam", 210.00, 80,
                southMill, "Spruce", "CE-LVL-022",
                15, "Polyurethane", 45.0);

        northMill.listProduct(oakLog);
        northMill.listProduct(pineLog);
        northMill.listProduct(oakPlank);
        southMill.listProduct(pineBeam);
        southMill.listProduct(plywood);
        southMill.listProduct(lvl);

    }

    public User login(String username, String password) throws InvalidLoginException {

        for (User u : users) {
            if (u.login(username, password))
                return u;
        }
        throw new InvalidLoginException("Invalid username or password");
    }

    public ForestWorker registerWorker(String username, String password, String fullName, String crewCode) {
        ForestWorker worker = new ForestWorker(nextUserId++, username, password, fullName, crewCode);
        users.add(worker);
        return worker;
    }

    public Mill registerMill(String username, String password, String fullName, String location) {
        Mill mill = new Mill(nextUserId++, username, password, fullName, fullName, location);
        users.add(mill);
        return mill;
    }

    public List<TimberProduct> searchProducts(String keyword, String category, double maxPrice) {
        List<TimberProduct> results = new ArrayList<>();

        for (User u : users) {
            if (u instanceof Mill) {
                Mill mill = (Mill) u;
                List<TimberProduct> matches = mill.getCatalogue().filter(p -> {
                    boolean matchesKeyword = keyword == null || keyword.isBlank()
                            || p.getName().toLowerCase().contains(keyword.toLowerCase())
                            || p.getWoodSpecies().toLowerCase().contains(keyword.toLowerCase());
                    boolean matchesCategory = category == null || category.isBlank()
                            || p.getCategory().equalsIgnoreCase(category);
                    boolean matchesPrice = maxPrice <= 0 || p.getPrice() <= maxPrice;
                    return matchesKeyword && matchesCategory && matchesPrice && p.isAvailable();
                });
                results.addAll(matches);
            }
        }
        return results;
    }

    public ProductionJob placeJob(ForestWorker worker, CuttingStrategy cuttingStrategy,
            TransportStrategy transportStrategy) throws EmptyRequestException, InsufficientStockException {

        ProductionJob job = new ProductionJob(nextJobId++, worker, worker.getRequestList(), cuttingStrategy,
                transportStrategy);
        job.addObserver(new SmsNotification("+ 30 69" + worker.getUserId() + "0000000"));
        job.addObserver(logger);

        job.checkout();

        allJobs.add(job);
        worker.addJob(job);
        worker.clearRequest();

        return job;

    }

    public ProductionJob findJobById(int jobId) throws JobNotFoundException {
        for (ProductionJob j : allJobs) {
            if (j.getJobId() == jobId)
                return j;
        }
        throw new JobNotFoundException("Job #" + jobId + " not found.");
    }

    public TimberProduct findProductById(int productId) {
        for (User u : users) {
            if (u instanceof Mill) {
                try {
                    return ((Mill) u).getCatalogue().findById(productId);
                } catch (JobNotFoundException ignored) {
                }
            }
        }
        return null;
    }

    public List<User> getUsers() {
        return users;
    }

    public List<ProductionJob> getAllJobs() {
        return allJobs;
    }

    public OperationsLogger getLogger() {
        return logger;
    }

    public int getNextProductId() {
        return nextProductId++;
    }
}
