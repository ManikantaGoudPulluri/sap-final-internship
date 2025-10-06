import { useEffect, useState } from "react";

// Match the S/4HANA OData fields
type Material = {
  matnr: string;
  ersda: string;
  ernam: string;
  pstat: string;
  mtart: string;
  mbrsh: string;
  matkl: string;
};

export default function App() {
  const [materials, setMaterials] = useState<Material[]>([]);
  const [error, setError] = useState<string | null>(null);

  useEffect(() => {
    fetch("/api/materials") // backend proxy
      .then((res) => {
        if (!res.ok) throw new Error(`HTTP ${res.status}`);
        return res.json();
      })
      .then(setMaterials)
      .catch((err) => setError(err.message));
  }, []);

  return (
    <div className="p-6">
      <h1 className="text-2xl font-bold mb-4">Material List</h1>

      {error && <p className="text-red-500">Error: {error}</p>}
      {materials.length === 0 && !error && <p>Loading...</p>}

      <table className="table-auto border-collapse border border-gray-400 w-full">
        <thead>
          <tr className="bg-gray-200">
            <th className="border px-2 py-1">Matnr</th>
            <th className="border px-2 py-1">Ersda</th>
            <th className="border px-2 py-1">Ernam</th>
            <th className="border px-2 py-1">Pstat</th>
            <th className="border px-2 py-1">Mtart</th>
            <th className="border px-2 py-1">Mbrsh</th>
            <th className="border px-2 py-1">Matkl</th>
          </tr>
        </thead>
        <tbody>
          {materials.map((m, i) => (
            <tr key={i}>
              <td className="border px-2 py-1">{m.matnr}</td>
              <td className="border px-2 py-1">{formatSapDate(m.ersda)}</td>
              <td className="border px-2 py-1">{m.ernam}</td>
              <td className="border px-2 py-1">{m.pstat}</td>
              <td className="border px-2 py-1">{m.mtart}</td>
              <td className="border px-2 py-1">{m.mbrsh}</td>
              <td className="border px-2 py-1">{m.matkl}</td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}

// Utility: Convert SAP date format /Date(1745712000000)/ → YYYY-MM-DD
function formatSapDate(sapDate: string): string {
  if (!sapDate) return "";
  const match = sapDate.match(/Date\((\d+)\)/);
  if (!match) return sapDate;
  const date = new Date(parseInt(match[1], 10));
  return date.toISOString().split("T")[0];
}
