public class Program {
    public static void main(String[] args) {
        ModelPart airplane = new ModelPart("Airplane");
        airplane.addChild(new ModelPart("Fuselage"));
        airplane.addChild(new ModelPart("Wings"));
        airplane.addChild(new ModelPart("Tail"));

        ModelPart fueslage = airplane.getPart("Fuselage");
        fueslage.addChild(new ModelPart("Cockpit"));
        fueslage.addChild(new ModelPart("Cabin"));

        ModelPart wings = airplane.getPart("Wings");
        wings.addChild(createWing("LeftWing"));
        wings.addChild(createWing("RightWing"));

        ModelPart tail = airplane.getPart("Tail");
        tail.addChild(new ModelPart("Tailplane"));
        tail.addChild(new ModelPart("Elevator"));
        tail.addChild(new ModelPart("Rudder"));
        tail.addChild(new ModelPart("Fin"));

        ModelPart cockpit = fueslage.getPart("Cockpit");
        cockpit.addProperty("width", "15");
        cockpit.addProperty("length", "15");

        ModelPart cabin = fueslage.getPart("Cabin");
        cabin.addProperty("windows", "25");
        cabin.addProperty("seats", "250");

        print(airplane);
        print(wings.getPart("LeftWing"));
        print(cabin);
        print(tail);

    }

    private static ModelPart createWing(String name) {
        ModelPart wing = new ModelPart(name);
        wing.addChild(new ModelPart("Engine 1"));
        wing.addChild(new ModelPart("Engine 2"));
        wing.addChild(new ModelPart("Flaps"));
        wing.addChild(new ModelPart("Aileron"));
        return wing;
    }

    private static void print(ModelPart part) {
        print(part, "");
        System.out.println(part.toJSON());
        System.out.println();
    }

    private static void print(ModelPart part, String tab) {
        System.out.println(tab + part.getName());
        for (int i = 0; i < part.getChildren().size(); i++) {
            print(part.getChildren().get(i), tab + "   ");
        }
    }
}
