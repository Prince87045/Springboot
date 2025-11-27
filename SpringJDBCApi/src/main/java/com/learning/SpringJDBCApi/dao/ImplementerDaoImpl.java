package com.learning.SpringJDBCApi.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository("dao")
public class ImplementerDaoImpl implements IImplementerDao {
	
	@Autowired
	private DataSource dataSource;
	private String SQL_QUERY = "Select * from implementers";
	List<Implementer> implementers;

	@Override
	public List<Implementer> getImplementersInfo() {
		// TODO Auto-generated method stub
		System.out.println("DataSource implementation class is "+dataSource.getClass().getName());
		try {
			Connection connection = dataSource.getConnection();
			System.out.println("Connection Name from Hikari CP: "+connection.getClass().getName());
			
			PreparedStatement pstmnt = connection.prepareStatement(SQL_QUERY);
			ResultSet rs = pstmnt.executeQuery();
			implementers = new ArrayList<Implementer>();
			while(rs.next()) {
				Implementer impl  = new Implementer();
				Integer id  = rs.getInt(1);
				impl.setId(id);
				String name = rs.getString(2);
				impl.setName(name);
				String city = rs.getString(3);
				impl.setCity(city);
				implementers.add(impl);
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return implementers;
	}

}
