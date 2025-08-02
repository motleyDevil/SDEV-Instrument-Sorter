package nnauta_week13;

//Begin Subclass FamWoodwind
public class FamWoodwind extends SoundBlown {

    //Constructor
    public FamWoodwind(String name) {
        super(name);
    }

    /**
     *
     * @inheritDoc
     */
    @Override
    public String getFamilyName() {
        return "woodwind";
    }

    /**
     *
     * @inheritDoc
     */
    @Override
    public String toString() {
        return this.name;
    }

} //End Subclass FamWoodwind
