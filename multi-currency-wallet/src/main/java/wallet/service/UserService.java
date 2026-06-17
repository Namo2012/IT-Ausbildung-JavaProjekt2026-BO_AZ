package wallet.service;

import java.util.List;
import wallet.model.User;
import wallet.model.Wallet;
import wallet.repository.UserRepository;
import wallet.repository.WalletRepository;

public class UserService {
	private UserRepository userRepository = new UserRepository();
	private WalletRepository walletRepository = new WalletRepository();

	public User createUser(String name) {
		int id = userRepository.getUsers().size() + 1;
		Wallet wallet = new Wallet();
		wallet.setId(id);
		User user = new User(id, name, wallet);
		userRepository.addUser(user);
		walletRepository.saveWallet(wallet, id);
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
		return userRepository.getUsers();
	}
}