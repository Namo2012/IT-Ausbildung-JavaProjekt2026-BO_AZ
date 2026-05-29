package wallet.service;

import java.util.List;
import wallet.model.User;
import wallet.model.Wallet;
import wallet.repository.Users;

public class UserService {
	private Users users = new Users();

	public User createUser(String name) {
		int id = users.getUsers().size() + 1;
		Wallet wallet = new Wallet();
		User user = new User(id, name, wallet);
		users.getUsers().add(user);
		return user;
	}

	public User getUser(String name) {
		for (User user : getUsers()) {
			if (name.equals(user.getName())) {
				return user;
			}
		}
		return null;
	}

	public List<User> getUsers() {
		return users.getUsers();
	}
}