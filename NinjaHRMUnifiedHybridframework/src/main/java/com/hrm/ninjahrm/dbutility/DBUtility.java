package com.hrm.ninjahrm.dbutility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import com.hrm.ninjahrm.fileutility.FileUtility;
import com.mysql.cj.jdbc.Driver;

public class DBUtility {
	static Connection con = null;
    static ResultSet result = null;
    static FileUtility fLib = new FileUtility();

	public void getDbConnection() throws Throwable {

		try {

			Driver driver = new Driver();
			DriverManager.registerDriver(driver);
			con = DriverManager.getConnection(fLib.getDataFromPropertiesFile("DBUrl"),
					fLib.getDataFromPropertiesFile("DBUsername"), fLib.getDataFromPropertiesFile("DBPassword"));
		} catch (Exception e) {

			e.printStackTrace();
		}
	}

	public void closeDbConnection() throws Throwable {

		try {
			con.close();
		} catch (Exception e) {}
	}


	public static ResultSet executeSelectQuery(String query) {
		try {
			Statement stat = con.createStatement();
			result = stat.executeQuery(query);
		} catch (Exception e) {
		}
		return result;
	}
	public static int executeUpdateQuery(String query) {
		int result = 0;
		try {
		Statement stat = con.createStatement();
			result = stat.executeUpdate(query);

		} catch (Exception e) {
	      e.printStackTrace();
		}
		return result;
	}
	public boolean executeQueryVerifyAndGetData(String query, int columnIndex, String expectedData) throws Throwable {

		boolean flag = false;

		result = con.createStatement().executeQuery(query);
		while (result.next()) {
			if (result.getString(columnIndex).equals(expectedData)) {
				flag = true;
				break;
			}
		}

		if (flag) {
			System.out.println(expectedData + "----> Data verified in Database");
			return true;
		} else {
			System.out.println(expectedData + "----> Data is not verified in Database");
			return false;
		}
	}
	
	public static int executeNonSelectQuery(String query) {
      int result = 0;
		try {
			Statement stat = con.createStatement();
			result = stat.executeUpdate(query);
		} catch (Exception e) {}
	
		return result;
	}



}

