package com.jenezarrett.school;
import java.util.*;
import org.springframework.http.*;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api")
public class SchoolApiController {
 private final JdbcTemplate jdbc;
 private static final Map<String,String[]> FIELDS=Map.of(
 "students",new String[]{"name","email","grade"},
 "teachers",new String[]{"name","email","subject"},
 "courses",new String[]{"name","teacher","room"},
 "attendance",new String[]{"student","date","status"},
 "grades",new String[]{"student","course","score"},
 "payments",new String[]{"student","concept","amount"});
 public SchoolApiController(JdbcTemplate jdbc){this.jdbc=jdbc;}
 @GetMapping("/summary") public Map<String,Integer> summary(){
  Map<String,Integer> out=new LinkedHashMap<>();
  FIELDS.keySet().forEach(k->out.put(k,jdbc.queryForObject("SELECT COUNT(*) FROM "+k,Integer.class)));
  return out;
 }
 @GetMapping("/{module}") public List<Map<String,Object>> list(@PathVariable("module") String module){
  check(module); return jdbc.queryForList("SELECT * FROM "+module+" ORDER BY id DESC");
 }
 @PostMapping("/{module}") public ResponseEntity<?> create(@PathVariable("module") String module,@RequestBody Map<String,Object> body){
  check(module);
  if (body == null) return ResponseEntity.badRequest().body(Map.of("error", "Falta el contenido del registro."));
  String[] fields=FIELDS.get(module);
  for(String f:fields) if(body.get(f)==null || body.get(f).toString().isBlank()) return ResponseEntity.badRequest().body(Map.of("error","Completa todos los campos."));
  String cols=String.join(",",fields); String marks=String.join(",",Collections.nCopies(fields.length,"?"));
  Object[] vals=Arrays.stream(fields).map(body::get).toArray();
  jdbc.update("INSERT INTO "+module+" ("+cols+") VALUES ("+marks+")",vals);
  return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("ok",true));
 }
 @DeleteMapping("/{module}/{id}") public ResponseEntity<?> delete(@PathVariable("module") String module,@PathVariable("id") long id){
  check(module); int n=jdbc.update("DELETE FROM "+module+" WHERE id=?",id);
  return n==0?ResponseEntity.notFound().build():ResponseEntity.ok(Map.of("ok",true));
 }
 private void check(String module){if(!FIELDS.containsKey(module))throw new IllegalArgumentException("Módulo no válido");}
 @ExceptionHandler(IllegalArgumentException.class)
 public ResponseEntity<?> handleInvalidModule(IllegalArgumentException ex){
  return ResponseEntity.badRequest().body(Map.of("error", ex.getMessage()));
 }
}
