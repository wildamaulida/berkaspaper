package App;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import org.junit.jupiter.api.Test;

class UserListWrapperTest {

    @Test
    void shouldStoreAndReturnUserList() {
        // Arrange
        UserListWrapper wrapper = new UserListWrapper();
        ArrayList<User> users = new ArrayList<>();
        users.add(new User("Ayu", "ayu@example.test", "secret"));

        // Act
        wrapper.setUsers(users);

        // Assert
        assertThat(wrapper.getUsers()).isSameAs(users);
        assertThat(wrapper.getUsers()).containsExactlyElementsOf(users);
    }

    @Test
    void shouldAllowNullUserList() {
        // Arrange
        UserListWrapper wrapper = new UserListWrapper();

        // Act
        wrapper.setUsers(null);

        // Assert
        assertThat(wrapper.getUsers()).isNull();
    }
}
