package wallet.service;

import java.util.List;
import wallet.model.User;
import wallet.model.Wallet;
import wallet.repository.UserRepository;
import wallet.repository.WalletRepository;

public class UserService {
	// Erstellung der Objekte der jeweiligen Klassen um auf die Datenbank zugreifen
	// zu können
	private UserRepository userRepository = new UserRepository();
	private WalletRepository walletRepository = new WalletRepository();

	// Erstellt einen neuen Benutzer inklusive zugehörigem Wallet
	public User createUser(String name) {
		// neue id berechnen: Anzahl aller vorhandenen User + 1 (damit sie eindeutig
		// ist)
		int id = userRepository.getUsers().size() + 1;
		Wallet wallet = new Wallet();
		// dem Wallet die gleiche id wie dem User geben (1 User = 1 Wallet)
		wallet.setId(id);
		// neues User-Objekt mit id, name und dem zugehörigen Wallet erstellen und in
		// der Datenbank speichern
		User user = new User(id, name, wallet);
		userRepository.addUser(user);
		walletRepository.saveWallet(wallet, id);
		return user;
	}

	// Gibt alle Benutzer zurück, die in der Datenbank gespeichert sind
	public List<User> getUsers() {
		return userRepository.getUsers();
	}

	// Sucht einen Benutzer anhand seines Namens
	public User getUser(String name) {
		// durch alle vorhandenen User gehen
		for (User user : getUsers()) {
			// prüfen ob der Name übereinstimmt
			if (name.equals(user.getName())) {
				return user;
			}
		}
		return null;
	}
}