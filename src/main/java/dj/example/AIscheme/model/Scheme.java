package dj.example.aischeme.model;

public class Scheme {

    private String name;
    private String description;
    private String reason;
    private String benefit;
    private String applyLink;

    public Scheme() {
    }

    public Scheme(String name, String description, String reason, String benefit, String applyLink) {
        this.name = name;
        this.description = description;
        this.reason = reason;
        this.benefit = benefit;
        this.applyLink = applyLink;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getBenefit() {
        return benefit;
    }

    public void setBenefit(String benefit) {
        this.benefit = benefit;
    }

    public String getApplyLink() {
        return applyLink;
    }

    public void setApplyLink(String applyLink) {
        this.applyLink = applyLink;
    }
}