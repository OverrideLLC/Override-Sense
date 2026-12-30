# Política de Seguridad

## Versiones compatibles

Override Sense se encuentra en su **versión final (v1.0)** y no tiene nuevas actualizaciones planificadas.

| Versión | Soporte de seguridad |
| ------- | -------------------- |
| 1.0     | Reportes de vulnerabilidades revisados según disponibilidad de los mantenedores |

## Reportar una vulnerabilidad

**No reportes vulnerabilidades de seguridad mediante issues públicos.**

Utiliza el reporte privado de vulnerabilidades de GitHub:

1. Entra en la pestaña **Security** del repositorio.
2. Selecciona **Report a vulnerability**.
3. Describe el problema con el mayor detalle posible.

También puedes abrir directamente un borrador de aviso en:
https://github.com/OverrideLLC/Override-Sense/security/advisories/new

Incluye cuando sea posible:

- Descripción de la vulnerabilidad y su impacto.
- Pasos para reproducirla.
- Versión de la app y versión de Android afectadas.
- Cualquier propuesta de corrección que tengas.

## Alcance

- Todo el procesamiento de audio de la aplicación se realiza localmente en el dispositivo.
- La app no recopila ni envía audio a servidores externos.
- Los secretos de firma (`*.jks`, `*.keystore`, `keystore.properties`) no deben publicarse en el repositorio.

Gracias por ayudar a mantener la seguridad del proyecto.
