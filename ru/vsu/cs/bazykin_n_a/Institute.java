package ru.vsu.cs.bazykin_n_a;

public class Institute {

	public String name;
	public String address;

	/**
	 *
	 * @param name
	 * @param address
	 */
	public Institute(String name, String address) {
		this.name = name;
		this.address = address;
	}

	@Override
	public String toString() {
		return "ru.vsu.cs.bazykin_n_a.institute{" +
				"name='" + name + '\'' +
				", address='" + address + '\'' +
				'}';
	}
}