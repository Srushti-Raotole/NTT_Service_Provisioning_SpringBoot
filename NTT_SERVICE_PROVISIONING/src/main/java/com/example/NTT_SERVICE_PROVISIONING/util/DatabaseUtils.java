//package com.example.NTT_SERVICE_PROVISIONING.util;
//
//
//import com.example.NTT_SERVICE_PROVISIONING.exception.DatabaseOperationException;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.dao.DataAccessException;
//import org.springframework.dao.EmptyResultDataAccessException;
//import org.springframework.jdbc.core.BeanPropertyRowMapper;
//import org.springframework.jdbc.core.JdbcTemplate;
//import org.springframework.stereotype.Component;
//
//import java.util.*;
//
//@Slf4j
//@Component
//public class DatabaseUtils {
//
//    public List<String> fetchSingleColumnValues(JdbcTemplate jdbcTemplate, String sql, Object... args) {
//
//        try {
//            log.debug("Executing Procedure: {}", buildProcCall(sql, args));
//            return jdbcTemplate.query(sql,
//                    ps -> {
//                        for (int i = 0; i < args.length; i++) {
//                            ps.setObject(i + 1, args[i]);
//                        }
//                    },
//                    (rs, rowNum) -> rs.getString(1)
//            );
//        } catch (Exception e) {
//            log.error("executeProcedureAndFetchObjects: Error executing procedure {}", sql, e);
//            throw new DatabaseOperationException("Database error", e);
//        }
//    }
//
//    public <T> List<T> executeProcedureAndFetchObjects(JdbcTemplate jdbcTemplate, String sql, Class<T> type, Object... args) {
//
//        try {
//            log.debug("Executing Procedure: {}", buildProcCall(sql, args));
//
//            return jdbcTemplate.query(
//                    sql,
//                    new BeanPropertyRowMapper<>(type),
//                    args // <--- now passed after the RowMapper
//            );
//
//        } catch (Exception e) {
//            log.error("executeProcedureAndFetchObjects: Error executing procedure {}", sql, e);
//            throw new DatabaseOperationException("Database error", e);
//        }
//    }
//
//    public <T> T updateUsingProcedureWithDbOutput(
//            JdbcTemplate jdbcTemplate,
//            String sql,
//            Class<T> type,
//            Object... args
//    ) {
//        try {
//            log.debug("Executing Procedure: {}", buildProcCall(sql, args));
//            List<T> resultList = jdbcTemplate.query(
//                    sql,
//                    new BeanPropertyRowMapper<>(type), // ✅ FIXED
//                    args
//            );
//
//            if (!resultList.isEmpty()) {
//                return resultList.get(0); // ✅ Return T safely
//            }
//
//            return null; // or Optional<T>
//
//        } catch (Exception e) {
//            log.error("updateUsingProcedureWithDbOutput: Error executing procedure {}", sql, e);
//            throw new DatabaseOperationException("Database error", e);
//        }
//    }
//
//
//    private String buildProcCall(String sql, Object... args) {
//        StringBuilder sb = new StringBuilder();
//        int argIndex = 0;
//
//        for (int i = 0; i < sql.length(); i++) {
//            if (sql.charAt(i) == '?' && argIndex < args.length) {
//                Object arg = args[argIndex++];
//                sb.append(arg instanceof String ? "'" + arg + "'" : arg);
//            } else {
//                sb.append(sql.charAt(i));
//            }
//        }
//        return sb.toString();
//    }
//
//    public void executeProcedure(
//            JdbcTemplate jdbcTemplate,
//            String sql,
//            Object... args
//    ) {
//        try {
//            log.debug("Executing Procedure: {}", buildProcCall(sql, args));
//
//            if (args != null && args.length > 0) {
//                jdbcTemplate.update(sql, args);
//            } else {
//                jdbcTemplate.execute(sql);
//            }
//
//        } catch (Exception e) {
//            log.error("executeProcedure: Error executing procedure {}", sql, e);
//            throw new DatabaseOperationException("Database error", e);
//        }
//    }
//
//    public List<Map<String, Object>> executeProcedureAndFetchAsMap(
//            JdbcTemplate jdbcTemplate,
//            String sql,
//            Object... args
//    ) {
//        try {
//            log.debug("Executing Procedure: {}", buildProcCall(sql, args));
//            return jdbcTemplate.queryForList(sql, args);
//        }catch(EmptyResultDataAccessException e){
//            return  Collections.emptyList();
//        } catch (Exception e) {
//            log.error("executeProcedureAndFetchAsMap: Error executing procedure {}", sql, e);
//            throw new DatabaseOperationException("Database error", e);
//        }
//    }
//
//
//    public List<String> executeProcedureAndFetchAsStringList(
//            JdbcTemplate jdbcTemplate,
//            String sql,
//            Object... args
//    ) {
//        try {
//            log.debug("Executing Procedure: {}", buildProcCall(sql, args));
//
//            return jdbcTemplate.query(sql, args, (rs, rowNum) -> {
//                int columnCount = rs.getMetaData().getColumnCount();
//                StringBuilder rowData = new StringBuilder();
//
//                for (int i = 1; i <= columnCount; i++) {
//                    Object value = rs.getObject(i);
//                    rowData.append(value != null ? value.toString() : "null");
//
//                    if (i < columnCount) {
//                        rowData.append(", ");
//                    }
//                }
//
//                return rowData.toString();
//            });
//
//        } catch (Exception e) {
//            log.error("executeProcedureAndFetchAsStringList: Error executing procedure {}", sql, e);
//            throw new DatabaseOperationException("Database error", e);
//        }
//    }
//}