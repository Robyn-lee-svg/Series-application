public class SeriesModel{
    private String seriesId;
    private String seriesName;
    private int seriesAge;
    private int seriesNumberOfEpisodes;

    public SeriesModel(String seriesID, String seriesName, int seriesAge, int seriesNumberOfEpisodes){
        this.seriesId = seriesID;
        this.seriesName = seriesName;
        this.seriesAge = seriesAge;
        this. seriesNumberOfEpisodes = seriesNumberOfEpisodes;
    }

    public String getSeriesId() {
        return seriesId;
    }

    public String getSeriesName(){
        return seriesName;
    }

    public int getSeriesAge(){
        return seriesAge;
    }

    public int getSeriesNumberOfEpisodes() {
        return seriesNumberOfEpisodes;
    }

    public void setSeriesId (String seriesId) {
        this.seriesId = seriesId;
    }

    public void setSeriesName (String seriesName) {
        this.seriesName = seriesName;
    }

    public void setSeriesAge (int seriesAge){
        this.seriesAge = seriesAge;
    }

    public void setSeriesNumberOfEpisodes (int seriesNumberOfEpisodes){
        this.seriesNumberOfEpisodes = seriesNumberOfEpisodes;
    }

    public String toString(){
        return "SERIES ID: " + seriesId + "\n" +
                "SERIES NAME: " + seriesName + "\n" +
                "SERIES AGE: " + seriesAge + "\n" +
                "SERIES NUMBER OF EPISODES: " + seriesNumberOfEpisodes + "\n---------------------------";


    }
}
