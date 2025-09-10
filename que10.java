class patient {
    private String name;
    private int id;
    private String disease;
    private boolean idSet = false; // flag to restrict ID modification

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public String getDisease() {
        return disease;
    }

    public void setId(int id) {
        if (!idSet) {
            this.id = id;
            idSet = true;
        } else {
            System.out.println("ID is already set and cannot be modified.");
        }
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDisease(String disease) {
        this.disease = disease;
    }
}

public class que10{
    public static void main(String[] args) {
        patient pt =new patient();
        pt.setName("FDfd");
        pt.setId(1234);
        pt.setDisease("sdjnljfN");


        System.out.println(pt.getDisease());
        System.out.println(pt.getId());
        System.out.println(pt.getName());
    }
}