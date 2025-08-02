package nnauta_week13;

//Begin Subclass SoundFingered
public abstract class SoundFingered extends Instrument {

    //Constructor
    public SoundFingered(String name) {
        super(name);
    }

    /**
     *
     * @inheritDoc
     */
    @Override
    public String getPlayingMethod() {
        return "played with the fingers";
    }

} //End Subclass SoundFingered
