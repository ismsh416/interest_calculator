
import React, { useState } from 'react';

const API = import.meta.env.VITE_API_BASE || 'http://localhost:8080/api/v1';

export default function App() {
  const [apl, setApl] = useState(2000);
  const [aplUnit, setAplUnit] = useState('MONTH');
  const [comp, setComp] = useState('MONTHLY');
  const [aplOut, setAplOut] = useState(null);

  const [annualRate, setAnnualRate] = useState(24);
  const [rateUnit, setRateUnit] = useState('MONTH');
  const [rateOut, setRateOut] = useState(null);

  const [principal, setPrincipal] = useState(100000);
  const [months, setMonths] = useState(12);
  const [interestMode, setInterestMode] = useState('SIMPLE');
  const [interestComp, setInterestComp] = useState('MONTHLY');
  const [interestOut, setInterestOut] = useState(null);

  const postJson = async (url, body) => {
    const res = await fetch(url, { method: 'POST', headers: { 'Content-Type': 'application/json' }, body: JSON.stringify(body) });
    if (!res.ok) throw new Error(await res.text());
    return res.json();
  };

  const onConvertApl = async () => {
    try {
      const data = await postJson(`${API}/convert/amount-to-rate`, { amountPerLakh: Number(apl), periodUnit: aplUnit, compounding: comp });
      setAplOut(data);
    } catch (e) { alert(e.message) }
  };

  const onConvertRate = async () => {
    try {
      const data = await postJson(`${API}/convert/rate-to-amount`, { annualRatePercent: Number(annualRate), periodUnit: rateUnit });
      setRateOut(data);
    } catch (e) { alert(e.message) }
  };

  const onCalcInterest = async () => {
    try {
      const data = await postJson(`${API}/calc/interest`, {
        principal: Number(principal), annualRatePercent: Number(annualRate), months: Number(months), mode: interestMode, compounding: interestComp
      });
      setInterestOut(data);
    } catch (e) { alert(e.message) }
  };

  return (
    <div style={{ fontFamily: 'system-ui, Arial', padding: 24, maxWidth: 900, margin: '0 auto' }}>
      <h1>Interest Calculator</h1>
      <section style={{ border: '1px solid #eee', padding: 12, borderRadius: 10, marginBottom: 12 }}>
        <h3>Amount per Lakh → Rate</h3>
        <div style={{ display: 'flex', gap: 8, flexWrap: 'wrap' }}>
          <input type="number" value={apl} onChange={e=>setApl(e.target.value)} />
          <select value={aplUnit} onChange={e=>setAplUnit(e.target.value)}><option>DAY</option><option>MONTH</option><option>YEAR</option></select>
          <select value={comp} onChange={e=>setComp(e.target.value)}><option>DAILY</option><option>MONTHLY</option><option>YEARLY</option></select>
          <button onClick={onConvertApl}>Convert</button>
        </div>
        {aplOut && <div style={{marginTop:8}}>
          <div>Rate per period: {aplOut.ratePerPeriodPercent.toFixed(4)} %</div>
          <div>Annual (simple): {aplOut.annualSimplePercent.toFixed(4)} % p.a.</div>
          <div>Effective Annual: {aplOut.effectiveAnnualPercent.toFixed(4)} % p.a.</div>
        </div>}
      </section>

      <section style={{ border: '1px solid #eee', padding: 12, borderRadius: 10, marginBottom: 12 }}>
        <h3>Rate → Amount per Lakh</h3>
        <div style={{ display: 'flex', gap: 8, flexWrap: 'wrap' }}>
          <input type="number" value={annualRate} onChange={e=>setAnnualRate(e.target.value)} />
          <select value={rateUnit} onChange={e=>setRateUnit(e.target.value)}><option>DAY</option><option>MONTH</option><option>YEAR</option></select>
          <button onClick={onConvertRate}>Convert</button>
        </div>
        {rateOut && <div style={{marginTop:8}}>₹ {rateOut.amountPerLakhPerPeriod.toFixed(2)} per {rateUnit.toLowerCase()}</div>}
      </section>

      <section style={{ border: '1px solid #eee', padding: 12, borderRadius: 10 }}>
        <h3>Interest Calculator</h3>
        <div style={{ display: 'flex', gap: 8, flexWrap: 'wrap' }}>
          <input type="number" value={principal} onChange={e=>setPrincipal(e.target.value)} />
          <input type="number" value={annualRate} onChange={e=>setAnnualRate(e.target.value)} />
          <input type="number" value={months} onChange={e=>setMonths(e.target.value)} />
          <select value={interestMode} onChange={e=>setInterestMode(e.target.value)}><option>SIMPLE</option><option>COMPOUND</option></select>
          <select value={interestComp} onChange={e=>setInterestComp(e.target.value)}><option>DAILY</option><option>MONTHLY</option><option>YEARLY</option></select>
          <button onClick={onCalcInterest}>Calculate</button>
        </div>
        {interestOut && <div style={{marginTop:8}}>
          <div>Interest: ₹ {interestOut.interest.toFixed(2)}</div>
          <div>Total: ₹ {interestOut.total.toFixed(2)}</div>
          <div>Effective Annual: {interestOut.effectiveAnnualPercent.toFixed(4)} % p.a.</div>
        </div>}
      </section>
    </div>
  );
}
