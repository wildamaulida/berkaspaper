package App;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

public class UserListWrapperTest {

    @Test
    void testDefaultNull() {
        UserListWrapper wrapper = new UserListWrapper();

        assertNull(wrapper.getUsers());
    }

    @Test
    void testSetterGetter() {
        UserListWrapper wrapper = new UserListWrapper();
        ArrayList<User> list = new ArrayList<>();
        list.add(new User("peserta", "peserta@gmail.com", "123"));
        wrapper.setUsers(list);

        assertEquals(1, wrapper.getUsers().size());
        assertEquals("peserta", wrapper.getUsers().get(0).getUsername());
    }
}