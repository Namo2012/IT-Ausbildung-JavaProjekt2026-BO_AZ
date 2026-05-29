package wallet.repository;

import java.util.ArrayList;
import java.util.List;
import wallet.model.User;

public class Users {
	private List<User> users;

	public Users() {
		this.users = new ArrayList();
	}

	public List<User> getUsers() {
		return users;
	}

	public void setUsers(List<User> users) {
		this.users = users;
	}
}