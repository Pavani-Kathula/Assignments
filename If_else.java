public class If_else {
    
    // 1. Positive Number
    static void checkPositive() {
        int num = 10;
        if (num > 0) {
            System.out.println("Positive Number");
        }
    }

    // 2. Divisible by 5
    static void divisibleByFive() {
        int num = 25;
        if (num % 5 == 0) {
            System.out.println("Divisible by 5");
        }
    }

    // 3. Even Number
    static void checkEven() {
        int num = 12;
        if (num % 2 == 0) {
            System.out.println("Even Number");
        }
    }

    // 4. Voting Eligibility
    static void votingEligibility() {
        int age = 20;
        if (age >= 18) {
            System.out.println("Eligible to Vote");
        }
    }

    // 5. Number Between 10 and 50
    static void numberRange() {
        int num = 25;
        if (num >= 10 && num <= 50) {
            System.out.println("Number is between 10 and 50");
        }
    }

    // 6. Driving License
    static void drivingLicense() {
        int age = 20;
        if (age >= 18) {
            System.out.println("Eligible for Driving License");
        }
    }

    // 7. Two Digit Number
    static void twoDigitNumber() {
        int num = 45;
        if (num >= 10 && num <= 99) {
            System.out.println("Two Digit Number");
        }
    }

    // 8. Parking Fee
    static void parkingFee() {
        int hours = 5;
        int fee = hours * 20;

        if (hours > 3) {
            fee = fee + 50;
        }

        System.out.println("Parking Fee: " + fee);
    }

    // 9. Secret Number
    static void secretNumber() {
        int num = 707;

        int firstDigit = num / 100;
        int lastDigit = num % 10;

        if (num >= 100 && num <= 999 &&
            num % 7 == 0 && firstDigit == lastDigit) {
            System.out.println("Secret Number");
        }
    }

    // 10. Buses Required
    static void busesRequired() {
        int students = 85;
        int capacity = 40;

        int buses = (students + capacity - 1) / capacity;

        System.out.println("Buses Required: " + buses);
    }

    // 11. Water the Trees
    static void waterTrees() {
        int trees = 10;
        int waterPerTree = 2;
        int availableWater = 18;

        int requiredWater = trees * waterPerTree;

        if (availableWater < requiredWater) {
            System.out.println("Extra Water Needed: "
                    + (requiredWater - availableWater) + " litres");
        }
    }

    // 12. Water Tank Overflow
    static void waterTank() {
        int capacity = 100;
        int water = 85;
        int addedWater = 20;

        int totalWater = water + addedWater;

        if (totalWater > capacity) {
            System.out.println("Overflow: "
                    + (totalWater - capacity) + " litres");
        }
    }

    // 13. Weight Limit
    static void weightLimit() {
        int maximumWeight = 15;
        int currentWeight = 12;
        int addedWeight = 5;

        int totalWeight = currentWeight + addedWeight;

        if (totalWeight > maximumWeight) {
            System.out.println("Exceeded by "
                    + (totalWeight - maximumWeight) + " kg");
        }
    }

    // 14. Chocolate Distribution
    static void chocolateDistribution() {
        int chocolates = 53;
        int students = 8;

        if (chocolates % students == 0) {
            System.out.println("Distribution Possible");
        } else {
            System.out.println("Distribution Not Possible");
        }
    }

    // 15. Package Delivery
    static void packageDelivery() {
        int packages = 15;
        int capacity = 4;
        int availableTrips = 3;

        int requiredTrips = (packages + capacity - 1) / capacity;

        if (requiredTrips <= availableTrips) {
            System.out.println("All Deliveries Possible");
        } else {
            System.out.println("More Trips Required");
        }
    }

    // 16. Bus Seating Puzzle
    static void busSeating() {
        int seats = 50;
        int men = 18;
        int women = men * 2;
        int totalPassengers = men + women;

        if (totalPassengers <= seats) {
            System.out.println("All Passengers Can Fit");
        } else {
            System.out.println("All Passengers Cannot Fit");
        }
    }

    // 17. Box Contains 50 Balls
    static void ballPuzzle() {
        int totalBalls = 50;

        // Blue = B, Red = 2B, Green = B + 5
        // Total = B + 2B + B + 5 = 50
        int remaining = totalBalls - 5;

        if (remaining % 4 == 0) {
            System.out.println("Exactly 50 Balls Possible");
        } else {
            System.out.println("Exactly 50 Balls Not Possible");
        }
    }

    // 18. Secret Number Conditions
    static void checkSecretConditions() {
        int num = 54;

        if (num >= 1 && num <= 100 &&
            num % 4 == 0 && num % 6 == 0 &&
            num % 8 != 0 && num % 10 == 2) {
            System.out.println("All Conditions Satisfied");
        } else {
            System.out.println("Conditions Not Satisfied");
        }
    }

    // 19. Exam Performance
    static void examPerformance() {
        int marks = 82;

        if (marks >= 90 && marks <= 100) {
            System.out.println("Outstanding");
        } else if (marks >= 75) {
            System.out.println("Excellent");
        } else if (marks >= 60) {
            System.out.println("Good");
        } else if (marks >= 40) {
            System.out.println("Average");
        } else if (marks >= 0) {
            System.out.println("Fail");
        } else {
            System.out.println("Invalid Marks");
        }
    }

    // 20. Airport Boarding Priority
    static void airportBoarding() {
        int age = 65;

        if (age >= 60) {
            System.out.println("Senior Citizen Boarding");
        } else if (age >= 18) {
            System.out.println("Regular Boarding");
        } else if (age >= 5) {
            System.out.println("Child Boarding");
        } else if (age >= 0) {
            System.out.println("Infant Boarding");
        } else {
            System.out.println("Invalid Age");
        }
    }

    // 21. Internet Speed Classification
    static void internetSpeed() {
        int speed = 75;

        if (speed >= 100) {
            System.out.println("Excellent");
        } else if (speed >= 50) {
            System.out.println("Very Good");
        } else if (speed >= 20) {
            System.out.println("Good");
        } else if (speed >= 5) {
            System.out.println("Slow");
        } else if (speed >= 0) {
            System.out.println("Very Slow");
        } else {
            System.out.println("Invalid Speed");
        }
    }

    // 22. Mobile Battery Status
    static void batteryStatus() {
        int battery = 15;

        if (battery >= 80 && battery <= 100) {
            System.out.println("Battery Full");
        } else if (battery >= 50) {
            System.out.println("Battery Good");
        } else if (battery >= 20) {
            System.out.println("Battery Low");
        } else if (battery >= 1) {
            System.out.println("Critical Battery");
        } else if (battery == 0) {
            System.out.println("Phone Switched Off");
        } else {
            System.out.println("Invalid Battery Percentage");
        }
    }

    public static void main(String[] args) {
        checkPositive();
        divisibleByFive();
        checkEven();
        votingEligibility();
        numberRange();
        drivingLicense();
        twoDigitNumber();
        parkingFee();
        secretNumber();
        busesRequired();
        waterTrees();
        waterTank();
        weightLimit();
        chocolateDistribution();
        packageDelivery();
        busSeating();
        ballPuzzle();
        checkSecretConditions();
        examPerformance();
        airportBoarding();
        internetSpeed();
        batteryStatus();
    }
}

