package nnauta_week13;

//Begin Subclass Instrument
public abstract class Instrument {

    protected String name;

    //Constructor
    public Instrument(String name) {
        this.name = name;
    }

    /**
     * Method getName - used to get object name
     *
     * @return - object name
     */
    public String getName() {
        return name;
    }

    /**
     * Method getPlayingMethod - abstract to build out extended classes to
     * return playing method
     *
     * @return playing method
     */
    public abstract String getPlayingMethod();

    /**
     * Method getFamilyName - abstract to build out extended classes to return
     * family name
     *
     * @return family name
     */
    public abstract String getFamilyName();

    /**
     * Method getDisplayDescription - builds string of name, family and playing
     * method for all objects
     *
     * @return object name, family and playing method in a string
     */
    public String getDisplayDescription() {
        return String.format("The %s is a %s instrument and is %s.",
                getName(), getFamilyName(), getPlayingMethod());
    }

} //End Subclass Instrument
