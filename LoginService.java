package web.service;

/**
 * Business logic for login validation.
 */
public class LoginService {

	public static boolean login(String username, String password, String dob) {
		if (username == null || password == null || dob == null) {
			return false;
		}

		username = username.trim();
		password = password.trim();
		dob = dob.trim();

		return "ahsan".equals(username)
				&& "ahsan_pass".equals(password)
				&& "1990-01-01".equals(dob);
	}
}