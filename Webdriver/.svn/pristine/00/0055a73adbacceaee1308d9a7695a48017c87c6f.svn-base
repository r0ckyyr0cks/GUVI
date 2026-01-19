package helper;

import java.sql.Connection;
import java.sql.SQLException;

import org.apache.commons.dbcp.BasicDataSource;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ConnectionPoolListener implements ISuiteListener,ITestListener {
	
	private final String DBDriver = "com.microsoft.sqlserver.jdbc.SQLServerDriver";
	private final ReadConfigProperty prop = new ReadConfigProperty();
	private final String url = "jdbc:sqlserver://" + prop.getHost() + ":1433;databaseName=" + prop.getDbName() + ";selectMethod=cursor;sendStringParametersAsUnicode=false";
	private BasicDataSource source = null;
	public static Connection connection = null;
	
	
	private void intiDatabase() {
		try {
			source = new BasicDataSource();
			source.setDriverClassName(DBDriver);
			source.setUsername(prop.getDbUserName());
			source.setPassword(prop.getDbPassword());
			source.setUrl(url);
			source.setInitialSize(10);
			connection = source.getConnection();
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	@Override
	public void onFinish(ISuite arg0) {
		try {
			if(connection != null){
				connection.close();
				connection = null;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void onStart(ISuite arg0) {
		System.out.println("===============================================");
		System.out.println("=============== " + arg0.getName()+ " Started " + "===================");
		System.out.println("===============================================");
		intiDatabase();
		
	}
	
	public static Connection getConnectionObject(){
		return connection;
	}


	@Override
	public void onFinish(ITestContext arg0) {
		
	}


	@Override
	public void onStart(ITestContext arg0) {
		System.out.println("===============================================");
		System.out.println("=============== " + arg0.getName()+ " Started " + "===================");
		System.out.println("===============================================");
		
	}


	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult arg0) {
		// TODO Auto-generated method stub
		
	}


	@Override
	public void onTestFailure(ITestResult arg0) {
		GenericHelper.takeScreenShot(arg0.getClass() + "." + arg0.getMethod().getMethodName());
		ButtonHelper.clickLogout();
	}


	@Override
	public void onTestSkipped(ITestResult arg0) {
		// TODO Auto-generated method stub
		
	}


	@Override
	public void onTestStart(ITestResult arg0) {
		// TODO Auto-generated method stub
		
	}


	@Override
	public void onTestSuccess(ITestResult arg0) {
		// TODO Auto-generated method stub
		
	}

}
