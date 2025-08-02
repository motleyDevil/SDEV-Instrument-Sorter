package nnauta_week13;

//Begin Subclass FamBrass
public class FamBrass extends SoundBlown {

    //Constructor
    public FamBrass(String name) {
        super(name);
    }

    /**
     *
     * @inheritDoc
     */
    @Override
    public String getFamilyName() {
        return "brass";
    }

    /**
     *
     * @inheritDoc
     */
    @Override
    public String toString() {
        return this.name;
    }

} //End Subclass FamBrass
