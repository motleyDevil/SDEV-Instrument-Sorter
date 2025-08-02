package nnauta_week13;

//Begin Subclass SoundStruck
public abstract class SoundStruck extends Instrument {

    //Constructor
    public SoundStruck(String name) {
        super(name);
    }

    /**
     *
     * @inheritDoc
     */
    @Override
    public String getPlayingMethod() {
        return "struck";
    }

} //End Subclass SoundStruck
