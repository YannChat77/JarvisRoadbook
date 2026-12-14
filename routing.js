// Experimental personal-use adapter. No API key. GPS coordinates are sent only on explicit route request.
export async function calculateRoute(points, {avoidHighways=false, avoidTolls=false, signal}={}) {
  if (!Array.isArray(points) || points.length < 2 || points.some(p=>!Number.isFinite(p.lat)||!Number.isFinite(p.lon)||Math.abs(p.lat)>90||Math.abs(p.lon)>180)) throw new Error("Coordonnées invalides");
  const request={locations:points.map(({lat,lon})=>({lat,lon})),costing:"motorcycle",costing_options:{motorcycle:{use_trails:0,use_highways:avoidHighways?0:0.5,use_tolls:avoidTolls?0:0.5}},units:"kilometers",language:"fr-FR"};
  const response=await fetch("https://valhalla1.openstreetmap.de/route",{method:"POST",headers:{"Content-Type":"application/json","X-Client-Id":"JarvisRoadbook-personal"},body:JSON.stringify(request),signal});
  if(!response.ok) throw new Error("Service itinéraire indisponible : "+response.status);
  const {trip}=await response.json();
  if(!trip?.legs?.length) throw new Error("Aucun itinéraire");
  return {distanceKm:trip.summary.length,durationSeconds:trip.summary.time,legs:trip.legs.map(l=>({shape:l.shape,maneuvers:l.maneuvers.map(m=>({instruction:m.instruction,type:m.type,begin:m.begin_shape_index,end:m.end_shape_index,lengthKm:m.length}))})),speedLimit:null};
}
// Highway and toll preferences are not absolute exclusions. Never infer speed limits.
