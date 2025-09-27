import { useState } from 'react'
import './index.css'
import { GoogleOAuthProvider} from '@react-oauth/google'
import CustomButton from './components/CustomButton'



function App() {
  const [count, setCount] = useState(0)
 
  return (
    <GoogleOAuthProvider clientId={import.meta.env.VITE_CLIENT_ID!}>
       
      <div className='flex flex-col bg-background place-content-center items-center h-svh w-svw'>
        <h1 className='text-[4rem] text-white font-bold py-10'>📧 Email Client</h1>
        <CustomButton/>
      </div>
  
    </GoogleOAuthProvider>
  )
}

export default App

