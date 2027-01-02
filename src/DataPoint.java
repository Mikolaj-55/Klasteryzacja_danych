public class DataPoint {
    private int id;
    private double[] features;
    private int clusterId = -1;

    public DataPoint(int id, double[] features){
        this.id = id;
        this.features = features;
    }

    public int getId() {
        return id;
    }

    public double[] getFeatures() {
        return features;
    }

    public int getClusterId() {
        return clusterId;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setFeatures(double[] features) {
        this.features = features;
    }

    public void setClusterId(int clusterId) {
        this.clusterId = clusterId;
    }
}

