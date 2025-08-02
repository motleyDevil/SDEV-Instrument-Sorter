package nnauta_week13;

//Begin Subclass FamStrings
public class FamStrings extends SoundFingered {

    //Constructor
    public FamStrings(String name) {
        super(name);
    }

    /**
     *
     * @inheritDoc
     */
    @Override
    public String getFamilyName() {
        return "stringed";
    }

    /**
     * @inheritDoc
     */
    @Override
    public String toString() {
        return this.name;
    }
} //End Subclass FamStrings
