package nnauta_week13;

//Begin Subclass SoundBlown
public abstract class SoundBlown extends Instrument {

    //Constructor
    public SoundBlown(String name) {
        super(name);
    }

    /**
     * @inheritDoc
     */
    @Override
    public String getPlayingMethod() {
        return "played by mouth";
    }

} //End Subclass SoundBlown
