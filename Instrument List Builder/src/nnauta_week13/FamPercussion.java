package nnauta_week13;

//Begin Subclass FamPercussion
public class FamPercussion extends SoundStruck {

    //Constructor
    public FamPercussion(String name) {
        super(name);
    }

    /**
     *
     * @inheritDoc
     */
    @Override
    public String getFamilyName() {
        return "percussion";
    }

    /**
     *
     * @inheritDoc
     */
    @Override
    public String toString() {
        return this.name;
    }
} //End Subclass FamPercussion
