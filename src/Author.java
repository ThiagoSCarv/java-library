import java.time.LocalDate;

public class Author {
    private Integer id;
    private String name;
    private LocalDate birthDate;

    public Author(Integer id, String name, LocalDate birthDate) {
        this.setId(id);
        this.setName(name);
        this.setBirthDate(birthDate);
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }
}
