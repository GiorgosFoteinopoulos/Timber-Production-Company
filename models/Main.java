package models;

import java.util.List;
import java.util.Scanner;

import enums.JobStatus;
import exceptions.EmptyRequestException;
import exceptions.InsufficientStockException;
import exceptions.InvalidLoginException;
import exceptions.JobNotFoundException;
import interfaces.CuttingStrategy;
import interfaces.TransportStrategy;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final TimberCompany company = new TimberCompany();

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║     Welcome to Timber Company System     ║");
        System.out.println("╚══════════════════════════════════════════╝");

        boolean running = true;
        while (running) {
            User user = promptLogin();
            if (user == null) {
                running = false;
            } else if (user instanceof ForestWorker) {
                showWorkerMenu((ForestWorker) user);
            } else if (user instanceof Mill) {
                showMillMenu((Mill) user);
            } else if (user instanceof Admin) {
                showAdminMenu((Admin) user);
            }
        }

        System.out.println("\nThank you for using the Timber Company System. Goodbye!");
        scanner.close();
    }

    private static User promptLogin() {
        System.out.println("\n--------------------------------------------");
        System.out.println(" 1. Login");
        System.out.println(" 0. Exit");
        System.out.print(" Choice: ");

        String choice = scanner.nextLine().trim();
        if (choice.equals("0"))
            return null;

        System.out.print("Username: ");
        String username = scanner.nextLine().trim();
        System.out.print(" Password: ");
        String password = scanner.nextLine().trim();

        try {
            User user = company.login(username, password);
            System.out.println("Welcome, " + user.getUsername() + "! (" + user.getRole() + ")");
            return user;
        } catch (InvalidLoginException e) {
            System.out.println(" x " + e.getMessage());
            return promptLogin();
        }
    }

    private static void showWorkerMenu(ForestWorker worker) {
        boolean inMenu = true;
        while (inMenu) {
            System.out.println("\n======== WORKER MENU ====================");
            System.out.println("1. Browse / search products");
            System.out.println("2. Add product to request");
            System.out.println("3. Remove product from request");
            System.out.println("4. View current request");
            System.out.println("5. Place production job");
            System.out.println("6. View my job history");
            System.out.println("7. Update job status");
            System.out.println("0. Logout");
            System.out.print(" Choice: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    searchProducts();
                    break;
                case "2":
                    addToRequest(worker);
                    break;
                case "3":
                    removeFromRequest(worker);
                    break;
                case "4":
                    viewRequest(worker);
                    break;
                case "5":
                    placeJob(worker);
                    break;
                case "6":
                    viewJobHistory(worker);
                    break;
                case "7":
                    updateJobStatus(worker);
                    break;
                case "0":
                    inMenu = false;
                    break;
                default:
                    System.out.println(" Invalid option.");
            }
        }
    }

    private static void showMillMenu(Mill mill) {
        boolean inMenu = true;
        while (inMenu) {
            System.out.println("\n========= MILL MENU ====================");
            System.out.println("1. View my catalogue");
            System.out.println("2. List a new Raw Log");
            System.out.println("3. List a new Processed Lumber");
            System.out.println("4. List a new Engineered Panel");
            System.out.println("5. Remove a product");
            System.out.println("0. Logout");
            System.out.print(" Choice: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    viewCatalogue(mill);
                    break;
                case "2":
                    listRawLog(mill);
                    break;
                case "3":
                    listProcessedLumber(mill);
                    break;
                case "4":
                    listEngineeredPanel(mill);
                    break;
                case "5":
                    removeProduct(mill);
                    break;
                case "0":
                    inMenu = false;
                    break;
                default:
                    System.out.println(" Invalid option.");
            }
        }
    }

    private static void showAdminMenu(Admin admin) {
        boolean inMenu = true;
        while (inMenu) {
            System.out.println("\n=========== ADMIN MENU =====================");
            System.out.println(" 1. View all jobs");
            System.out.println(" 2. Cancel a job");
            System.out.println("3. Dispatch a job");
            System.out.println("4. Generate report");
            System.out.println("5. View operations log");
            System.out.println(" 0. Logout");
            System.out.print(" Choice: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    admin.viewAllJobs();
                    break;
                case "2":
                    adminCancelJob(admin);
                    break;
                case "3":
                    adminDispatchJob();
                    break;
                case "4":
                    System.out.println(admin.generateReport());
                    break;
                case "5":
                    admin.getLogger().printAllLogs();
                case "0":
                    inMenu = false;
                    break;
                default:
                    System.out.println(" Invalid option");
                    break;
            }
        }
    }

    private static void searchProducts() {
        System.out.print(" Keyword (blank = all)                               : ");
        String keyword = scanner.nextLine().trim();
        System.out.print(" Category (RawLog / ProcessedLumber / EngineeredPanel / blank): ");
        String category = scanner.nextLine().trim();
        System.out.print(" Max price -- 0 for no limit                       : ");
        double maxPrice = 0;
        try {
            maxPrice = Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            maxPrice = 0;
        }

        List<TimberProduct> results = company.searchProducts(keyword, category, maxPrice);
        System.out.println("\n -- Search Results (" + results.size() + ") -----------------------");
        if (results.isEmpty())
            System.out.println(" No products found.");
        else
            for (TimberProduct p : results)
                System.out.println("  . " + p);
    }

    private static void addToRequest(ForestWorker worker) {
        searchProducts();
        System.out.print("\n Product ID to add: ");
        try {
            int productId = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Quantity             : ");
            int qty = Integer.parseInt(scanner.nextLine().trim());

            TimberProduct product = company.findProductById(productId);
            if (product == null) {
                System.out.println(" x Product not found.");
                return;
            }
            worker.addToRequest(product, qty);
            System.out.println(" Added: " + product.getName() + " x" + qty);
        } catch (InsufficientStockException e) {
            System.out.println(" x " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println(" x Invalid input.");
        }
    }

    private static void removeFromRequest(ForestWorker worker) {
        viewRequest(worker);
        System.out.print("\n Product ID to remove: ");
        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            boolean removed = worker.removeFromRequest(id);
            System.out.println(removed ? " Removed." : " x Product not found in request.");
        } catch (NumberFormatException e) {
            System.out.println(" x Invalid input.");
        }
    }

    private static void viewRequest(ForestWorker worker) {
        System.out.println("\n --- Current Request List -------------");
        if (worker.getRequestList().isEmpty()) {
            System.out.println(" Request list is empty.");
            return;
        }
        for (OrderLine line : worker.getRequestList())
            System.out.println(line);
        System.out.printf("%n Request Total : EUR%.2f%n", worker.getRequestTotal());
    }

    private static void placeJob(ForestWorker worker) {
        viewRequest(worker);
        if (worker.getRequestList().isEmpty())
            return;

        System.out.println("\n Cutting method:");
        System.out.println(" 1. Selective Cutting (15% of order value)");
        System.out.println(" 2. Clear Cutting (50 EUR/line + 5 EUR/unit)");
        System.out.println(" 3. Sanitation Cutting (20 EUR/unit, min EUR 100)");
        System.out.print(" Choice: ");

        CuttingStrategy cutting;

        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "2":
                cutting = new ClearCutting();
                break;
            case "3":
                cutting = new SanitationCutting();
                break;
            default:
                cutting = new SelectiveCutting();
                break;
        }

        System.out.println("\n Transport method:");
        System.out.println(" 1. Truck Transport (EUR 8/unit");
        System.out.println(" 2. Rail Transport (EUR 200 flat + EUR 3/unit");
        System.out.println(" 3. Water Transport (5% of order value, min EUR 150)");
        System.out.print(" Choice: ");
        TransportStrategy transport;

        switch (choice) {
            case "2":
                transport = new RailTransport();
                break;
            case "3":
                transport = new WaterTransport();
                break;
            default:
                transport = new TruckTransport();
                break;
        }

        try {
            ProductionJob job = company.placeJob(worker, cutting, transport);
            System.out.println("\n Job placed successfully!");
            System.out.println(" " + job);
        } catch (EmptyRequestException | InsufficientStockException e) {
            System.out.println(" x " + e.getMessage());
        }
    }

    private static void viewJobHistory(ForestWorker worker) {
        System.out.println("\n --- Your Job History ------------------------");
        if (worker.getJobHistory().isEmpty()) {
            System.out.println(" No jobs yet.");
            return;
        }

        for (ProductionJob j : worker.getJobHistory()) {
            System.out.println("---------------------------------------");
            System.out.println(" " + j);
        }
    }

    private static void updateJobStatus(ForestWorker worker) {
        viewJobHistory(worker);
        if (worker.getJobHistory().isEmpty())
            return;

        System.out.print("\n Job ID to update: ");
        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            ProductionJob job = company.findJobById(id);

            if (!job.getWorker().getUsername().equals(worker.getUsername())) {
                System.out.println(" x That job does not belong to you.");
                return;
            }
            System.out.println(" New status:");
            System.out.println("1. PROCESSING");
            System.out.println("2. QUALITY_CHECK");
            System.out.println("3. DISPATCHED");
            System.out.println("4. DELIVERED");
            System.out.print(" Choice: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    job.updateStatus(JobStatus.PROCESSING);
                    break;
                case "2":
                    job.updateStatus(JobStatus.QUALITY_CHECK);
                    break;
                case "3":
                    job.dispatch();
                    break;
                case "4":
                    job.deliver();
                    break;
                default:
                    System.out.println(" Invalid option.");
                    return;
            }
            System.out.println(" Status updated to:  " + job.getStatus());
        } catch (JobNotFoundException | IllegalStateException e) {
            System.out.println(" x " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println(" Invalid input.");
        }
    }

    private static void viewCatalogue(Mill mill) {
        System.out.println("\n -- Your Catalogue (" + mill.getMillName() + ") ---");
        System.out.print(mill.getCatalogue());
    }

    private static void listRawLog(Mill mill) {
        try {
            System.out.print(" Name             : ");
            String name = scanner.nextLine().trim();
            System.out.print(" Price (EUR)      : ");
            double price = Double.parseDouble(scanner.nextLine().trim());
            System.out.print(" Stock quantity   : ");
            int stock = Integer.parseInt(scanner.nextLine().trim());
            System.out.print(" Wood species     : ");
            String species = scanner.nextLine().trim();
            System.out.print(" Certification code : ");
            String cert = scanner.nextLine().trim();
            System.out.print(" Length (m)         : ");
            double length = Double.parseDouble(scanner.nextLine().trim());
            System.out.print(" Diameter (cm)      : ");
            double diameter = Double.parseDouble(scanner.nextLine().trim());
            System.out.println("Harvest zone     : ");
            String zone = scanner.nextLine().trim();

            RawLog p = new RawLog(company.getNextProductId(), name, price, stock, mill, species, cert, length, diameter,
                    zone);

            mill.listProduct(p);
            System.out.println(" Listed: " + p);
        } catch (IllegalArgumentException e) {
            System.out.println(" x" + e.getMessage());
        }
    }

    private static void listProcessedLumber(Mill mill) {
        try {
            System.out.print(" Name             : ");
            String name = scanner.nextLine().trim();
            System.out.print(" Price            : ");
            Double price = Double.parseDouble(scanner.nextLine().trim());
            System.out.print(" Stock quantity   : ");
            int stock = Integer.parseInt(scanner.nextLine().trim());
            System.out.print(" Wood species     : ");
            String species = scanner.nextLine().trim();
            System.out.print(" Certification code : ");
            String cert = scanner.nextLine().trim();
            System.out.print(" Dimensions         : ");
            String dimensions = scanner.nextLine().trim();
            System.out.print(" Finish           : ");
            String finish = scanner.nextLine().trim();
            System.out.print(" Kiln-dried? (y/n) : ");
            boolean kiln = scanner.nextLine().trim().equalsIgnoreCase("y");

            ProcessedLumber p = new ProcessedLumber(company.getNextProductId(), name, price, stock, mill, species, cert,
                    dimensions, finish, kiln);
            mill.listProduct(p);
            System.out.println(" Listed: " + p);
        } catch (IllegalArgumentException e) {
            System.out.println(" x " + e.getMessage());
        }
    }

    private static void listEngineeredPanel(Mill mill) {
        try {
            System.out.print(" Name            : ");
            String name = scanner.nextLine().trim();
            System.out.print(" Price (EUR)     : ");
            double price = Double.parseDouble(scanner.nextLine().trim());
            System.out.print(" Stock quantity  : ");
            int stock = Integer.parseInt(scanner.nextLine().trim());
            System.out.print(" Wood species    : ");
            String species = scanner.nextLine().trim();
            System.out.print(" Certification code : ");
            String cert = scanner.nextLine().trim();
            System.out.print(" Layer count         : ");
            int layers = Integer.parseInt(scanner.nextLine().trim());
            System.out.print(" Bond type          : ");
            String bond = scanner.nextLine().trim();
            System.out.print(" Thickness (mm)   : ");
            double thickness = Double.parseDouble(scanner.nextLine().trim());

            EngineeredPanel p = new EngineeredPanel(company.getNextProductId(), name, price, stock, mill, species, cert,
                    layers, bond, thickness);
            mill.listProduct(p);
            System.out.println(" Listed: " + p);
        } catch (IllegalArgumentException e) {
            System.out.println(" x " + e.getMessage());
        }
    }

    private static void removeProduct(Mill mill) {
        viewCatalogue(mill);
        System.out.print("\n Product ID to remove: ");
        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            boolean removed = mill.removeProduct(id);
            System.out.println(removed ? " Product removed." : " x Product not found.");
        } catch (NumberFormatException e) {
            System.out.println(" x Invalid input.");
        }
    }

    private static void adminCancelJob(Admin admin) {
        admin.viewAllJobs();
        System.out.print("\n Job ID to cancel: ");
        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            admin.cancelJob(id);
        } catch (NumberFormatException e) {
            System.out.println(" X Invalid input.");
        }
    }

    private static void adminDispatchJob() {
        System.out.print("\n Job ID to dispatch: ");
        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            ProductionJob job = company.findJobById(id);
            job.dispatch();
            System.out.println(" Job #" + id + " marked as DISPATCHED.");
        } catch (JobNotFoundException | IllegalStateException e) {
            System.out.println(" x " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println(" X Invalid input.");
        }
    }

}
