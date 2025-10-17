package model;

public class ActionHistorique {
    private final String action;
    private final String details;

    public ActionHistorique(String action, String details) {
        this.action = action;
        this.details = details;
    }

    @Override
    public String toString() {
        return "📝 Action: " + action + " | Détail: " + details;
    }
}
