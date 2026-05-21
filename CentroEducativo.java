package centroEducativo ;

	import java.util.ArrayList;
	import java.util.List;

	public class CentroEducativo {
	    public static void main(String[] args) {
	       
	        int[] notas = {
	            8, 8, 9, 7, 6, 5, -1,  // Sección 1
	            5, 5, 5, 4, 3, 2, -1,  // Sección 2 (Descendiente completa)
	            7, 8, 8, 8, 9, 10, -1  // Sección 3
	        };

	        List<List<Integer>> secciones = new ArrayList<>();
	        List<Integer> seccionActual = new ArrayList<>();

	        for (int n : notas) {
	            if (n == -1) {
	                if (!seccionActual.isEmpty()) {
	                    secciones.add(new ArrayList<>(seccionActual));
	                    seccionActual.clear();
	                }
	            } else {
	                seccionActual.add(n);
	            }
	        }
	        if (!seccionActual.isEmpty()) {
	            secciones.add(seccionActual);
	        }

	        int seccionMasRepeticiones = -1;

	        System.out.println("--- EJERCICIO 3: CENTRO EDUCATIVO ---");

	        for (int i = 0; i < secciones.size(); i++) {
	            List<Integer> nts = secciones.get(i);
	            int idSeccion = i + 1;

	            int repConsecutivas = 0;
	            int maxRepSeccion = 0;
	            boolean esDescendente = true;
	            int aprobados = 0;

	            if (!nts.isEmpty()) {
	                if (nts.get(0) >= 6) aprobados++; // Supongamos que se aprueba con 6
	            }

	            for (int j = 1; j < nts.size(); j++) {
	                if (nts.get(j) >= 6) aprobados++;

	        
	                if (nts.get(j).equals(nts.get(j - 1))) {
	                    repConsecutivas++;
	                    if (repConsecutivas > maxRepSeccion) {
	                        maxRepSeccion = repConsecutivas;
	                    }
	                } else {
	                    repConsecutivas = 0;
	                }

	        
	                if (nts.get(j) >= nts.get(j - 1)) {
	                    esDescendente = false;
	                }
	            }

	            int maxRepRepeticiones = 0;
				if (maxRepSeccion > maxRepRepeticiones) {
	                maxRepRepeticiones = maxRepSeccion;
	                seccionMasRepeticiones = idSeccion;
	            }

	            if (esDescendente && nts.size() > 1) {
	                System.out.println("La Sección " + idSeccion + " mantiene un comportamiento descendente completo.");
	            }

	            // Calcular porcentaje de aprobación sin alterar orden
	            double pctAprobacion = nts.isEmpty() ? 0 : ((double) aprobados / nts.size()) * 100;
	            System.out.printf("Porcentaje de aprobación de la Sección %d: %.2f%%\n", idSeccion, pctAprobacion);
	        }

	        System.out.println("Sección con más repeticiones consecutivas: Sección " + seccionMasRepeticiones);
	    }
	}

