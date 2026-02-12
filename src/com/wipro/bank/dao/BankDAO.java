package com.wipro.bank.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import com.wipro.bank.bean.TransferBean;
import com.wipro.bank.util.DBUtil;

public class BankDAO {

	private Connection con;

	public BankDAO() {

		this.con = DBUtil.getDBConnection();
	}

	public boolean validateAccount(String accountNumber) throws SQLException {
		String query = "SELECT Account_Number FROM account_table WHERE Account_Number = ?";
		PreparedStatement ps = con.prepareStatement(query);
		ps.setString(1, accountNumber);
		ResultSet rs = ps.executeQuery();
		return rs.next();
	}

	public float findBalance(String accountNumber) throws SQLException {
		if (validateAccount(accountNumber)) {
			String query = "SELECT Balance FROM account_table WHERE Account_Number = ?";
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1, accountNumber);
			ResultSet rs = ps.executeQuery();
			rs.next();
			return rs.getFloat("Balance");
		} else {
			return -1;
		}
	}

	public boolean updateBalance(String accountNumber, float newBalance) {
		try {
			if (validateAccount(accountNumber)) {
				PreparedStatement ps = con
						.prepareStatement("UPDATE account_table SET Balance = ? WHERE Account_Number = ?");
				ps.setFloat(1, newBalance);
				ps.setString(2, accountNumber);
				ps.executeUpdate();
				return true;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	public boolean transferMoney(TransferBean transferBean) {
        try {
            String query = "INSERT INTO transfer_table(TRANSACTION_ID, ACCOUNT_NUMBER, BENEFICIARY_ACCOUNT_NUMBER, TRANSACTION_DATE, TRANSACTION_AMOUNT)VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, generateSequenceNumber());
            ps.setString(2, transferBean.getFromAccountNumber());
            ps.setString(3, transferBean.getToAccountNumber());
            ps.setDate(4, new Date(transferBean.getDateOfTransaction().getTime()));
            ps.setFloat(5, transferBean.getAmount());
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

	public int generateSequenceNumber() {
		String query="SELECT transactionID_seq1.NEXTVAL FROM dual";
		try {
			PreparedStatement ps=con.prepareStatement(query);
			ResultSet rs = ps.executeQuery();
			rs.next();
			int seqNumber=rs.getInt(1);
			return seqNumber;
		} catch (SQLException e) {
			e.printStackTrace();
			return 0;
		}
	}
}
