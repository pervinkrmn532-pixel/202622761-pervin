public enum Department {
    SALES("영업", 600000, 100000),
    DEVELOPMENT("개발", 300000, 0),
    PRODUCTION("생산", 400000, 0),
    ADMINISTRATION("총무", 100000, 100000);

    final String label;
    final int allowance;
    final int transport;

    Department(String label, int allowance, int transport) {
        this.label = label;
        this.allowance = allowance;
        this.transport = transport;
    }
}