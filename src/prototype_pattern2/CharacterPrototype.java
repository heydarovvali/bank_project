package prototype_pattern2;

public abstract class CharacterPrototype implements Cloneable {
    private String name;
    private String type;

    public CharacterPrototype(String name, String type) {
        this.name = name;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }
    public void setName(String name) {
        this.name = name;
    }

    public abstract void attack();

    @Override
    public CharacterPrototype clone() {
        try {
            return (CharacterPrototype) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Clone not supported", e);
        }
    }

}
