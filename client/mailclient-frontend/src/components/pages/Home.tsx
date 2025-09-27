import { useEffect, useState } from "react"
import { useLocation } from "react-router";

export default function Home(){
    const [subjects, setSubjects] = useState<string[]>([]);
    const {state} = useLocation();
    const {accessToken} = state;

    useEffect(()=>{
        fetch("http://localhost:8080/api/v1/account",{
            method: "POST",
            body: JSON.stringify({
                accessToken: accessToken
            }),
            headers:{
                "Content-type": "application/json"
            }
        })
        .then(response => response.json())
        .then(json => setSubjects(json));
    },[]);
    return (
        <div className="dark bg-background h-svh">
            <h1 className="text-white text-3xl">Account</h1>
            {subjects.length!=0 && subjects.map(subject =>{
                return <h1 className="text-white">{subject}</h1>
            })}
        </div>
    );
}