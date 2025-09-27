import { useGoogleLogin } from "@react-oauth/google";
import { Button } from "./ui/button";
import Google from "./icons/Google";
import { useNavigate } from "react-router";


export default function CustomButton(){
  const navigate = useNavigate();
    const login = useGoogleLogin({
        onSuccess: (tokenResp) =>{
            console.log("Hello World");
          console.log(tokenResp.access_token);
          navigate("/account",{ state: {accessToken: tokenResp.access_token as string}});
        },
        onError: (error)=> console.log(error),
        scope: 'https://www.googleapis.com/auth/gmail.readonly'
      })
    return (
        <div>
            <Button onClick={()=>login()}><Google/>Login with Google</Button>
        </div>
    )
}