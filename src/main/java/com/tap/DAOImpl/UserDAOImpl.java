
package com.tap.DAOImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.UserDAO;
import com.tap.Model.User;
import com.tap.utility.DBConnection;

public class UserDAOImpl implements UserDAO{
	
	private static final String INSERT_QUERY="Insert into user(userName,password,email,address,role,"
			        +"createdDate,lastLoginDate) values (?,?,?,?,?,?,?)";
	private static final String SELECT_QUERY="select * from user where userId=?";
	private static final String UPDATE_QUERY="update user set userName=?,password=?,email=?,"
			        +"address=?,lastLoginDate=? where userId=?";
	private static final String DELETE_QUERY="Delete from user where userId=?";
	private static final String SELECT_ALL_QUERY="Select * from user";

	@Override
	public int addUser(User user) {
         Connection connection=DBConnection.getConnection();
         try {
        	 PreparedStatement pstmt=connection.prepareStatement(INSERT_QUERY);
        	 
        	 pstmt.setString(1, user.getUserName());
        	 pstmt.setString(2, user.getPassword());
        	 pstmt.setString(3, user.getEmail());
        	 pstmt.setString(4, user.getAddress());
        	 pstmt.setString(5, user.getRole());
        	 pstmt.setDate(6, new java.sql.Date(System.currentTimeMillis()));
        	 pstmt.setDate(7, new java.sql.Date(System.currentTimeMillis()));
        	 
        	 System.out.println(user.getUserName());
        	 System.out.println(user.getEmail());
        	 System.out.println(user.getRole());
        	 
        	 int i=pstmt.executeUpdate();
        	 return i;
         }
         catch(SQLException e) {
        	 System.out.println("sql error");
        	 e.printStackTrace();
         }
         return 0;
	}

	@Override
	public User getUser(int userId) {
	
		User user=null;
		Connection connection =DBConnection.getConnection();
		try{
			PreparedStatement pstmt=connection.prepareStatement(SELECT_QUERY);
			pstmt.setInt(1, userId);
			ResultSet res=pstmt.executeQuery();
			while(res.next()) {
				int id=res.getInt("userId");
				String userName=res.getString("userName");
				String password=res.getString("password");
				String email=res.getString("email");
				String address=res.getString("address");
				String role=res.getString("role");
				Timestamp createdDate=res.getTimestamp("createdDate");
				Timestamp lastLoginDate=res.getTimestamp("lastLoginDate");
				
				user=new User(id,userName,password,email,address,role,createdDate,lastLoginDate);
			}
		}catch(SQLException e) {
			e.printStackTrace();
		};
		return user;
	}

	@Override
	public void updateUser(User user) {
        Connection connection = DBConnection.getConnection();
        try {
        	PreparedStatement pstmt=connection.prepareStatement(UPDATE_QUERY);
        	pstmt.setString(1, user.getUserName());
       	    pstmt.setString(2, user.getPassword());
       	    pstmt.setString(3, user.getEmail());
       	    pstmt.setString(4, user.getAddress());
       	    pstmt.setTimestamp(5, new Timestamp(System.currentTimeMillis()));
       	    pstmt.setInt(6, user.getUserId());
       	    
       	    pstmt.executeUpdate();
        }catch(SQLException e) {
        	e.printStackTrace();
        }
	}

	@Override
	public void deleteUser(int userID) {
        
		Connection connection=DBConnection.getConnection();
		try {
			PreparedStatement pstmt=connection.prepareStatement(DELETE_QUERY);
			pstmt.setInt(1, userID);
			pstmt.executeUpdate();
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<User> getAllUsers() {
		
		List <User> list = new ArrayList<User>();
		Connection connection=DBConnection.getConnection();
		try {
			Statement stmt=connection.createStatement();
			ResultSet res=stmt.executeQuery(SELECT_ALL_QUERY);
			
			while(res.next()) {
				int id=res.getInt("userId");
				String userName=res.getString("userName");
				String password=res.getString("password");
				String email=res.getString("email");
				String address=res.getString("address");
				String role=res.getString("role");
				Timestamp createdDate=res.getTimestamp("createdDate");
				Timestamp lastLoginDate=res.getTimestamp("lastLoginDate");
				
				User user=new User(id,userName,password,email,address,role,createdDate,lastLoginDate);
				list.add(user);
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return list;
		
		
	}
	
	
	
	public User getUserByEmail(String email) {

	    User user = null;
	    String sql = "SELECT * FROM user WHERE email = ?";

	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement pstmt = conn.prepareStatement(sql)) {

	        pstmt.setString(1, email);

	        ResultSet rs = pstmt.executeQuery();

	        if (rs.next()) {

	            user = new User();

	            user.setUserId(rs.getInt("userId"));
	            user.setUserName(rs.getString("userName"));
	            user.setPassword(rs.getString("password"));
	            user.setEmail(rs.getString("email"));
	            user.setAddress(rs.getString("address"));
	            user.setRole(rs.getString("role"));
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return user;
	}
}
