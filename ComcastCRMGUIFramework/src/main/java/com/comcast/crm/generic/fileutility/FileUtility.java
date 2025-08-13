package com.comcast.crm.generic.fileutility;
//if anybody wants to call this method getDataFromPropertiesFile testcase writer is responsible to pass the key () arg is key
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FileUtility {
public String getDataFromPropertiesFile(String key) throws IOException
{
	FileInputStream fis=new FileInputStream("./configAppData/commondata.properties");
	Properties pObj=new Properties();
	pObj.load(fis);
	String data=pObj.getProperty(key);
	return data;
}
}
