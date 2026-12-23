package App;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import org.junit.jupiter.api.Test;

class UserListWrapperTest {

    @Test
    void shouldExposeUsersListAssignedToWrapper() {
        UserListWrapper wrapper = new UserListWrapper();
        ArrayList<User> users = new ArrayList<>();
        users.add(new User("Ayu", "ayu@example.test", "secret"));

        wrapper.setUsers(users);

        assertThat(wrapper.getUsers()).isSameAs(users);
        assertThat(wrapper.getUsers()).hasSize(1);
        assertThat(wrapper.getUsers().get(0).getEmail()).isEqualTo("ayu@example.test");
    }

    @Test
    void shouldAllowNullUsersList() {
        UserListWrapper wrapper = new UserListWrapper();

        wrapper.setUsers(null);

        assertThat(wrapper.getUsers()).isNull();
    }
}
