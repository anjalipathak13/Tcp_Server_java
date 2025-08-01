package Users;


import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;

@JacksonXmlRootElement(localName = "users")
public class UserData {
    @JacksonXmlProperty
    public int id;
    @JacksonXmlProperty
    public String name;

    public UserData() {}
    public UserData(int id, String name)
    {
        this.id= id;
        this.name= name;
    }
}
