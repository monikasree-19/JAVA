class AppConfiguration {

    static String appName;
    static String version;
    static int maxSessions;

    static {
        appName = "SmartApp";
        version = "2.0";
        maxSessions = 100;

        System.out.println("Application Configuration Loaded");
    }

    static void displayConfiguration() {
        System.out.println("Application Name: " + appName);
        System.out.println("Version: " + version);
        System.out.println("Maximum Sessions: " + maxSessions);
    }

    static boolean isVersionSupported(String checkVersion) {
        return version.equals(checkVersion);
    }

    public static void main(String[] args) {

        AppConfiguration.displayConfiguration();

        System.out.println();

        System.out.println("Is Version 2.0 Supported? "
                + AppConfiguration.isVersionSupported("2.0"));

        System.out.println("Is Version 3.0 Supported? "
                + AppConfiguration.isVersionSupported("3.0"));
    }
}