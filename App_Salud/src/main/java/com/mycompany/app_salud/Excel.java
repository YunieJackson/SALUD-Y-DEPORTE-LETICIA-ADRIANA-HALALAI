/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.app_salud;

import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.*;
import org.apache.poi.util.IOUtils;



/**
 *
 * @author Leticia
 */
public class Excel {
    
    private static final String ARCHIVO_EMOCIONES = "RegistroEmociones.xlsx";
    private static final String ARCHIVO_ACTIVIDADES = "RegistroActividades.xlsx";
    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static void guardarEmocion(String emocion, int intensidad, String rutaImagen) {
        try {
            File archivo = new File(ARCHIVO_EMOCIONES);
            XSSFWorkbook workbook;
            XSSFSheet sheet;
         
            if (archivo.exists()) {
                FileInputStream fis = new FileInputStream(archivo);
                workbook = new XSSFWorkbook(fis);
                sheet = workbook.getSheetAt(0);
                fis.close();
            } else {
                workbook = new XSSFWorkbook();
                sheet = workbook.createSheet("Emociones");
                crearEncabezadoEmociones(sheet, workbook);
            }

            int ultimaFila = sheet.getLastRowNum();
            Row nuevaFila = sheet.createRow(ultimaFila + 1);

            LocalDate fecha = LocalDate.now();
            String fechaStr = fecha.format(FORMATO_FECHA);

            Cell celdaFecha = nuevaFila.createCell(0);
            celdaFecha.setCellValue(fechaStr);
            aplicarEstiloCelda(celdaFecha, workbook, false);
            
            Cell celdaEmocion = nuevaFila.createCell(1);
            celdaEmocion.setCellValue(emocion);
            aplicarEstiloCelda(celdaEmocion, workbook, false);
            
            Cell celdaIntensidad = nuevaFila.createCell(2);
            celdaIntensidad.setCellValue(intensidad);
            aplicarEstiloCelda(celdaIntensidad, workbook, false);

            if (rutaImagen != null && !rutaImagen.isEmpty()) {
                insertarImagen(workbook, sheet, rutaImagen, ultimaFila + 1);
            }

            sheet.autoSizeColumn(0);
            sheet.autoSizeColumn(1);
            sheet.autoSizeColumn(2);

            FileOutputStream fos = new FileOutputStream(ARCHIVO_EMOCIONES);
            workbook.write(fos);
            fos.close();
            workbook.close();
            
            System.out.println("Emoción guardada");
            
        } catch (Exception e) {
            System.out.println("Error");
            e.printStackTrace();
        }
    }

    public static void guardarActividad(String actividad, int duracion, String rutaImagen) {
        try {
            File archivo = new File(ARCHIVO_ACTIVIDADES);
            XSSFWorkbook workbook;
            XSSFSheet sheet;

            if (archivo.exists()) {
                FileInputStream fis = new FileInputStream(archivo);
                workbook = new XSSFWorkbook(fis);
                sheet = workbook.getSheetAt(0);
                fis.close();
            } else {
                workbook = new XSSFWorkbook();
                sheet = workbook.createSheet("Actividades");
                crearEncabezadoActividades(sheet, workbook);
            }

            int ultimaFila = sheet.getLastRowNum();
            Row nuevaFila = sheet.createRow(ultimaFila + 1);

            LocalDate fecha = LocalDate.now();
            String fechaStr = fecha.format(FORMATO_FECHA);

            Cell celdaFecha = nuevaFila.createCell(0);
            celdaFecha.setCellValue(fechaStr);
            aplicarEstiloCelda(celdaFecha, workbook, false);
            
            Cell celdaActividad = nuevaFila.createCell(1);
            celdaActividad.setCellValue(actividad);
            aplicarEstiloCelda(celdaActividad, workbook, false);
            
            Cell celdaDuracion = nuevaFila.createCell(2);
            celdaDuracion.setCellValue(duracion + " min");
            aplicarEstiloCelda(celdaDuracion, workbook, false);

            if (rutaImagen != null && !rutaImagen.isEmpty()) {
                insertarImagen(workbook, sheet, rutaImagen, ultimaFila + 1);
            }

            sheet.autoSizeColumn(0);
            sheet.autoSizeColumn(1);
            sheet.autoSizeColumn(2);

            FileOutputStream fos = new FileOutputStream(ARCHIVO_ACTIVIDADES);
            workbook.write(fos);
            fos.close();
            workbook.close();
            
            System.out.println("Actividad guardada en Excel exitosamente");
            
        } catch (Exception e) {
            System.out.println("Error al guardar actividad");
            e.printStackTrace();
        }
    }

    private static void crearEncabezadoEmociones(XSSFSheet sheet, XSSFWorkbook workbook) {
        Row encabezado = sheet.createRow(0);
        
        Cell celdaFecha = encabezado.createCell(0);
        celdaFecha.setCellValue("FECHA");
        aplicarEstiloCelda(celdaFecha, workbook, true);
        
        Cell celdaEmocion = encabezado.createCell(1);
        celdaEmocion.setCellValue("EMOCIÓN");
        aplicarEstiloCelda(celdaEmocion, workbook, true);
        
        Cell celdaIntensidad = encabezado.createCell(2);
        celdaIntensidad.setCellValue("INTENSIDAD");
        aplicarEstiloCelda(celdaIntensidad, workbook, true);
        
        Cell celdaImagen = encabezado.createCell(3);
        celdaImagen.setCellValue("IMAGEN");
        aplicarEstiloCelda(celdaImagen, workbook, true);

        encabezado.setHeightInPoints(25);
    }

    private static void crearEncabezadoActividades(XSSFSheet sheet, XSSFWorkbook workbook) {
        Row encabezado = sheet.createRow(0);
        
        Cell celdaFecha = encabezado.createCell(0);
        celdaFecha.setCellValue("FECHA");
        aplicarEstiloCelda(celdaFecha, workbook, true);
        
        Cell celdaActividad = encabezado.createCell(1);
        celdaActividad.setCellValue("ACTIVIDAD");
        aplicarEstiloCelda(celdaActividad, workbook, true);
        
        Cell celdaDuracion = encabezado.createCell(2);
        celdaDuracion.setCellValue("DURACIÓN");
        aplicarEstiloCelda(celdaDuracion, workbook, true);
        
        Cell celdaImagen = encabezado.createCell(3);
        celdaImagen.setCellValue("IMAGEN");
        aplicarEstiloCelda(celdaImagen, workbook, true);

        encabezado.setHeightInPoints(25);
    }
    
    private static void aplicarEstiloCelda(Cell celda, XSSFWorkbook workbook, boolean esEncabezado) {
        XSSFCellStyle estilo = workbook.createCellStyle();
        XSSFFont fuente = workbook.createFont();
        
        if (esEncabezado) {
            fuente.setBold(true);
            fuente.setFontHeightInPoints((short) 12);
            fuente.setColor(IndexedColors.WHITE.getIndex());
            estilo.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
            estilo.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        } else {
            fuente.setFontHeightInPoints((short) 11);
            estilo.setFillForegroundColor(IndexedColors.LIGHT_YELLOW.getIndex());
            estilo.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        }
        
        estilo.setFont(fuente);
        estilo.setBorderTop(BorderStyle.THIN);
        estilo.setBorderBottom(BorderStyle.THIN);
        estilo.setBorderLeft(BorderStyle.THIN);
        estilo.setBorderRight(BorderStyle.THIN);
        estilo.setAlignment(HorizontalAlignment.CENTER);
        estilo.setVerticalAlignment(VerticalAlignment.CENTER);
        
        celda.setCellStyle(estilo);
    }
    
    private static void insertarImagen(XSSFWorkbook workbook, XSSFSheet sheet, String rutaImagen, int fila) {
        try {
            InputStream is = Excel.class.getResourceAsStream(rutaImagen);
            if (is == null) {
                File imgFile = new File(rutaImagen);
                if (imgFile.exists()) {
                    is = new FileInputStream(imgFile);
                } else {
                    System.out.println("No se pudo cargar la imagen: " + rutaImagen);
                    return;
                }
            }
            
            byte[] bytes = IOUtils.toByteArray(is);
            int pictureIdx = workbook.addPicture(bytes, Workbook.PICTURE_TYPE_PNG);
            is.close();
            
            XSSFDrawing drawing = sheet.createDrawingPatriarch();
            
            XSSFCreationHelper helper = workbook.getCreationHelper();
            XSSFClientAnchor anchor = helper.createClientAnchor();
            
            anchor.setCol1(3);
            anchor.setRow1(fila);
            anchor.setCol2(4);
            anchor.setRow2(fila + 1);
            
            XSSFPicture picture = drawing.createPicture(anchor, pictureIdx);
            
            Row row = sheet.getRow(fila);
            if (row != null) {
                row.setHeightInPoints(60);
            }
            
            sheet.setColumnWidth(3, 256 * 15);
            
        } catch (Exception e) {
            System.out.println("Error al insertar imagen");
            e.printStackTrace();
        }
    }
    
    public static void leerEmociones() {
        try {
            File archivo = new File(ARCHIVO_EMOCIONES);
            if (!archivo.exists()) {
                System.out.println("No hay registros de emociones todavía");
                return;
            }
            
            FileInputStream fis = new FileInputStream(archivo);
            XSSFWorkbook workbook = new XSSFWorkbook(fis);
            XSSFSheet sheet = workbook.getSheetAt(0);
            
            System.out.println("\n=== REGISTROS DE EMOCIONES ===");
            
            for (int i = 0; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row != null) {
                    Cell celdaFecha = row.getCell(0);
                    Cell celdaEmocion = row.getCell(1);
                    Cell celdaIntensidad = row.getCell(2);
                    
                    String fecha = (celdaFecha != null) ? celdaFecha.getStringCellValue() : "";
                    String emocion = (celdaEmocion != null) ? celdaEmocion.getStringCellValue() : "";
                    String intensidad = "";
                    
                    if (celdaIntensidad != null) {
                        if (celdaIntensidad.getCellType() == CellType.NUMERIC) {
                            intensidad = String.valueOf((int) celdaIntensidad.getNumericCellValue());
                        } else {
                            intensidad = celdaIntensidad.getStringCellValue();
                        }
                    }
                    
                    System.out.println(fecha + " | " + emocion + " | " + intensidad);
                }
            }
            
            fis.close();
            workbook.close();
            
        } catch (Exception e) {
            System.out.println("Error al leer emociones");
            e.printStackTrace();
        }
    }
    
    public static void leerActividades() {
        try {
            File archivo = new File(ARCHIVO_ACTIVIDADES);
            if (!archivo.exists()) {
                System.out.println("No hay registros de actividades todavía");
                return;
            }
            
            FileInputStream fis = new FileInputStream(archivo);
            XSSFWorkbook workbook = new XSSFWorkbook(fis);
            XSSFSheet sheet = workbook.getSheetAt(0);
            
            System.out.println("\n=== REGISTROS DE ACTIVIDADES ===");
            
            for (int i = 0; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row != null) {
                    Cell celdaFecha = row.getCell(0);
                    Cell celdaActividad = row.getCell(1);
                    Cell celdaDuracion = row.getCell(2);
                    
                    String fecha = (celdaFecha != null) ? celdaFecha.getStringCellValue() : "";
                    String actividad = (celdaActividad != null) ? celdaActividad.getStringCellValue() : "";
                    String duracion = (celdaDuracion != null) ? celdaDuracion.getStringCellValue() : "";
                    
                    System.out.println(fecha + " | " + actividad + " | " + duracion);
                }
            }
            
            fis.close();
            workbook.close();
            
        } catch (Exception e) {
            System.out.println("Error al leer");
            e.printStackTrace();
        }
    }

    public static java.util.List<String> obtenerRegistrosEmociones() {
        java.util.List<String> registros = new java.util.ArrayList<>();

        try {
            File archivo = new File(ARCHIVO_EMOCIONES);
            if (!archivo.exists()) {
                return registros; 
            }

            FileInputStream fis = new FileInputStream(archivo);
            XSSFWorkbook workbook = new XSSFWorkbook(fis);
            XSSFSheet sheet = workbook.getSheetAt(0);

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row != null) {
                    Cell celdaFecha = row.getCell(0);
                    Cell celdaEmocion = row.getCell(1);
                    Cell celdaIntensidad = row.getCell(2);

                    String fecha = (celdaFecha != null) ? celdaFecha.getStringCellValue() : "";
                    String emocion = (celdaEmocion != null) ? celdaEmocion.getStringCellValue() : "";
                    String intensidad = "";

                    if (celdaIntensidad != null) {
                        if (celdaIntensidad.getCellType() == CellType.NUMERIC) {
                            intensidad = String.valueOf((int) celdaIntensidad.getNumericCellValue());
                        } else {
                            intensidad = celdaIntensidad.getStringCellValue();
                        }
                    }

                    String registro = fecha + " - " + emocion + " (" + intensidad + "/10)";
                    registros.add(registro);
                }
            }

            fis.close();
            workbook.close();

        } catch (Exception e) {
            System.out.println("Error al obtener registros de emociones");
            e.printStackTrace();
        }

        return registros;
    }

    public static java.util.List<String> obtenerRegistrosActividades() {
        java.util.List<String> registros = new java.util.ArrayList<>();

        try {
            File archivo = new File(ARCHIVO_ACTIVIDADES);
            if (!archivo.exists()) {
                return registros; 
            }

            FileInputStream fis = new FileInputStream(archivo);
            XSSFWorkbook workbook = new XSSFWorkbook(fis);
            XSSFSheet sheet = workbook.getSheetAt(0);

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row != null) {
                    Cell celdaFecha = row.getCell(0);
                    Cell celdaActividad = row.getCell(1);
                    Cell celdaDuracion = row.getCell(2);

                    String fecha = (celdaFecha != null) ? celdaFecha.getStringCellValue() : "";
                    String actividad = (celdaActividad != null) ? celdaActividad.getStringCellValue() : "";
                    String duracion = (celdaDuracion != null) ? celdaDuracion.getStringCellValue() : "";

                    String registro = fecha + " - " + actividad + " (" + duracion + ")";
                    registros.add(registro);
                }
            }

            fis.close();
            workbook.close();

        } catch (Exception e) {
            System.out.println("Error al obtener registros");
            e.printStackTrace();
        }

        return registros;
    }

}

    

