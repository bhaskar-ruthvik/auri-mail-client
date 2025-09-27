import { StrictMode } from 'react'
import { createRoot } from 'react-dom/client'
import { BrowserRouter, Route, Routes } from "react-router";
import './index.css'
import App from './App.tsx'
import Home from './components/pages/Home.tsx';

createRoot(document.getElementById('root')!).render(
  <StrictMode>
 <main className='dark bg-background h-svh font-display'>
  <BrowserRouter>
    <Routes>
    <Route path='/' element={ <App /> } />
    <Route path='/account' element={<Home />} />
    </Routes>
  
  </BrowserRouter>
  </main>

    
     

  
  </StrictMode>,
)
