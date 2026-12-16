package obliterated.stuff.entity.entitytypes;

import lombok.Getter;
import lombok.Setter;
import obliterated.stuff.entity.Entity;

@Getter
@Setter
public class EntityPlayer extends Entity {
    private String name;
    private float health = 10;

    public EntityPlayer(String name) {
        super(name, 0, true);
        this.name = name;
    }
}
