package com.prac.core.problem.companies.ltm.dec2026;

import java.util.*;

// Class to represent a logistics route/edge between two hubs
class Route {
    String destination;
    String companyName;
    double maxWeightCapacity; // in kg or tons

    public Route(String destination, String companyName, double maxWeightCapacity) {
        this.destination = destination;
        this.companyName = companyName;
        this.maxWeightCapacity = maxWeightCapacity;
    }
}

// Helper class to track the path and state during BFS traversal
class ShipmentNode {
    String currentHub;
    int hops;
    List<String> routeDetails;

    public ShipmentNode(String currentHub, int hops, List<String> routeDetails) {
        this.currentHub = currentHub;
        this.hops = hops;
        this.routeDetails = new ArrayList<>(routeDetails);
    }
}

public class LogisticsShortestHop {
    // Adjacency list representing the logistics network: Hub -> List of outgoing Routes
    private Map<String, List<Route>> network = new HashMap<>();

    // Add a directed route between two hubs
    public void addRoute(String source, String destination, String companyName, double maxWeightCapacity) {
        network.putIfAbsent(source, new ArrayList<>());
        network.putIfAbsent(destination, new ArrayList<>());
        network.get(source).add(new Route(destination, companyName, maxWeightCapacity));
    }

    // Find the shortest hops for a shipment of a specific weight
    public void findShortestHops(String startHub, String endHub, double shipmentWeight) {
        if (!network.containsKey(startHub) || !network.containsKey(endHub)) {
            System.out.println("Error: Start or destination hub does not exist in the network.");
            return;
        }

        Queue<ShipmentNode> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        // Initialize BFS with the starting hub
        List<String> initialPath = new ArrayList<>();
        initialPath.add("Start at " + startHub);
        queue.add(new ShipmentNode(startHub, 0, initialPath));
        visited.add(startHub);

        while (!queue.isEmpty()) {
            ShipmentNode current = queue.poll();

            // Check if destination is reached
            if (current.currentHub.equals(endHub)) {
                System.out.println("=== Shipment Route Found ===");
                System.out.println("Cargo Weight: " + shipmentWeight + " kg");
                System.out.println("Minimum Hops: " + current.hops);
                System.out.println("Route Breakdown:");
                for (String step : current.routeDetails) {
                    System.out.println("  -> " + step);
                }
                return;
            }

            // Explore all valid outgoing routes from the current hub
            for (Route route : network.get(current.currentHub)) {
                // Only take the route if the hub hasn't been visited AND the company can carry the weight
                if (!visited.contains(route.destination) && route.maxWeightCapacity >= shipmentWeight) {
                    visited.add(route.destination);

                    List<String> newPath = new ArrayList<>(current.routeDetails);
                    newPath.add("Fly/Truck to " + route.destination + 
                                " [Company: " + route.companyName + 
                                ", Max Capacity: " + route.maxWeightCapacity + " kg]");

                    queue.add(new ShipmentNode(route.destination, current.hops + 1, newPath));
                }
            }
        }

        System.out.println("No valid route found from " + startHub + " to " + endHub + 
                           " that supports a weight of " + shipmentWeight + " kg.");
    }

    public static void main(String[] args) {
        LogisticsShortestHop logistics = new LogisticsShortestHop();

        // Building the logistics network (Source, Destination, Company, Max Weight in kg)
        logistics.addRoute("Bengaluru", "Mumbai", "BlueDart", 500.0);
        logistics.addRoute("Bengaluru", "Hyderabad", "Delhivery", 1200.0);
        logistics.addRoute("Mumbai", "Delhi", "BlueDart", 400.0);      // Lower weight limit
        logistics.addRoute("Mumbai", "Delhi", "DHL", 2000.0);          // Higher weight limit
        logistics.addRoute("Hyderabad", "Nagpur", "Gati", 1500.0);
        logistics.addRoute("Nagpur", "Delhi", "Gati", 1500.0);

        // Test Case 1: Heavy cargo (600 kg) from Bengaluru to Delhi
        // BlueDart (Mumbai -> Delhi) cannot carry 600 kg, so it must pick DHL
        logistics.findShortestHops("Bengaluru", "Delhi", 600.0);
        
        System.out.println();

        // Test Case 2: Extra heavy cargo (1400 kg) from Bengaluru to Delhi
        // Bengaluru -> Mumbai (500kg) is too small, so it takes the 3-hop route via Hyderabad & Nagpur
        logistics.findShortestHops("Bengaluru", "Delhi", 1400.0);
    }
}
