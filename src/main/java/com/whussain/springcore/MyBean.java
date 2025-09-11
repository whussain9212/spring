package com.whussain.springcore;

public class MyBean {

	private String property;

	public MyBean() {
	}

	public String getProperty() {
		return property;
	}

	public void setProperty(String property) {
		this.property = property;
	}
	public void printProperty() {
		System.out.println("Property Value: " + property);
	}

	public MyBean(String property) {
		this.property = property;
	}

	@Override
	public String toString() {
		return "MyBean{" +
				"property='" + property + '\'' +
				'}';
	}
}
