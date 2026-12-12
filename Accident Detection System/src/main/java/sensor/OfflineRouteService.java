package com.accidentdetection.sensor;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OfflineRouteService {

    public List<Road> getRoadNetwork() {

        List<Road> roads = new ArrayList<>();

        roads.add(new Road(
                "ROAD 1",
                "START",
                "JUNCTION A",
                2.0,
                15
        ));

        roads.add(new Road(
                "ROAD 2",
                "START",
                "JUNCTION B",
                3.5,
                8
        ));

        roads.add(new Road(
                "ROAD 3",
                "START",
                "JUNCTION C",
                2.8,
                20
        ));

        roads.add(new Road(
                "ROAD 4",
                "JUNCTION A",
                "HOSPITAL",
                3.0,
                12
        ));

        roads.add(new Road(
                "ROAD 5",
                "JUNCTION B",
                "HOSPITAL",
                2.5,
                6
        ));

        roads.add(new Road(
                "ROAD 6",
                "JUNCTION C",
                "HOSPITAL",
                2.0,
                18
        ));

        return roads;
    }

    public List<Road> getConnectedRoutes() {

        List<Road> routes = new ArrayList<>();

        routes.add(new Road(
                "ROUTE 1",
                "START",
                "HOSPITAL",
                5.0,
                27
        ));

        routes.add(new Road(
                "ROUTE 2",
                "START",
                "HOSPITAL",
                6.0,
                14
        ));

        routes.add(new Road(
                "ROUTE 3",
                "START",
                "HOSPITAL",
                4.8,
                38
        ));

        return routes;
    }

    public Road recommendRoute() {

        List<Road> routes = getConnectedRoutes();

        Road bestRoute = null;
        double bestScore = Double.MAX_VALUE;

        for (Road route : routes) {

            double score =
                    route.getDistanceKm()
                            + (route.getTrafficCount() * 0.2);

            if (score < bestScore) {
                bestScore = score;
                bestRoute = route;
            }
        }

        return bestRoute;
    }
}