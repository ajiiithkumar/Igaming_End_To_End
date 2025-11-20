package utils;

import java.util.Arrays;
import java.util.List;

public class TestResultStore {
    //Login Flags
    public static boolean isInvalidUsernameCheckPassed = false;
    public static boolean isInvalidPasswordCheckPassed = false;
    public static boolean isinvaliduserandpasswordcheckpassed = false;
    public static boolean isemptypasswordcheckstatus = false;
    public static boolean isemptyusernamecheckstatus = false;
    public static boolean isemptyuserandpasscheckstatus = false;
    public static boolean isminvalueusernamestatus = false;
    public static boolean isminvalpasswordstatus = false;
    public static boolean ismaxvalueusernamestatus = false;
    public static boolean ismaxvaluepasswordstatus = false;
    public static boolean isexactsixstatus = false;
    public static boolean iserrormessagenotdisplayedstatus=false;
    public static boolean isenteravalidusernamestatus=false;
    public static boolean isemptyverifystatus=false;
    public static boolean isalphanumericVerifystatus=false;
    public static boolean isalphanumericVerifyPassstatus=false;
    public static boolean isalphabetVerifyPassstatus=false;
    public static boolean isnumericVerifyPassstatus=false;
    public static boolean isspecialcharVerifyPassstatus=false;
    public static boolean isnospaceVerifyPassstatus=false;
    public static boolean isemojiVerifyPassstatus=false;
    public static boolean istamilVerifyPassstatus=false;
    public static boolean isuservisiblestatus=false;
    public static boolean ispassvisiblestatus=false;
    public static boolean isTabStatus=false;
    public static boolean isshiftTabStatus=false;
    public static boolean isblockuserstatus=false;
    public static boolean isvalidpassstatus=false;

    //Signup flags
    public static boolean isuservisiblesignupstatus=false;
    public static boolean iscodedrpselectstatus=false;
    public static boolean issignupmobileinrstatus=false;
    public static boolean iscountrydrpselectstatus=false;
    public static boolean isstatedrpselectstatus=false;
    public static boolean iscurrencydrpselectstatus=false;
    public static boolean isemailselectstatus=false;
    public static boolean ispassvisiblesignupstatus=false;
    public static boolean is18pluscheckboxstatus=false;
    public static boolean istcpageverifystatus=false;
    public static boolean isstatecomparisonstatus=false;

    public static String checkdetailsavailurl="https://apigatewayqa.digient.co/apigateway/public/api/accounts/checkUserDetails";

    public  static List<String>  expectedStatesAndUTs = Arrays.asList(
            "Andhra Pradesh", "Arunachal Pradesh", "Assam", "Bihar", "Chhattisgarh", "Goa",
            "Gujarat", "Haryana", "Himachal Pradesh", "Jharkhand", "Karnataka", "Kerala",
            "Madhya Pradesh", "Maharashtra", "Manipur", "Meghalaya", "Mizoram", "Nagaland",
            "Odisha", "Punjab", "Rajasthan", "Sikkim", "Tamil Nadu", "Telangana", "Tripura",
            "Uttar Pradesh", "Uttarakhand", "West Bengal", "Andaman and Nicobar Islands", "Chandigarh", "Dadra and Nagar Haveli and Daman and Diu",
            "Delhi", "Jammu and Kashmir", "Ladakh", "Lakshadweep", "Puducherry"
    );

}
