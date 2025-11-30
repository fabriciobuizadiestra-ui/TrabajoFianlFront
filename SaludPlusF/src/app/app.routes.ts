import { Routes } from '@angular/router';
import { CitaPresencial } from './components/cita-presencial/cita-presencial';
import { CitaPresencialInsert } from './components/cita-presencial/cita-presencial-insert/cita-presencial-insert';
import { CitaPresencialSearch } from './components/cita-presencial/cita-presencial-search/cita-presencial-search';
import { Medicamentos } from './components/medicamentos/medicamentos';
import { MedicamentosInsert } from './components/medicamentos/medicamentos-insert/medicamentos-insert';
import { MedicamentosSearch } from './components/medicamentos/medicamentos-search/medicamentos-search';
import { CitaMedicaInsert } from './components/cita-medica/cita-medica-insert/cita-medica-insert';
import { CitaMedica } from './components/cita-medica/cita-medica';
import { CitaMedicaList } from './components/cita-medica/cita-medica-list/cita-medica-list';
import { Usuario } from './components/usuario/usuario';
import { UsuarioList } from './components/usuario/usuario-list/usuario-list';
import { UsuarioInsert } from './components/usuario/usuario-insert/usuario-insert';
import { EventoPeligroso } from './components/evento-peligroso/evento-peligroso';
import { EventoPeligrosoList } from './components/evento-peligroso/evento-peligroso-list/evento-peligroso-list';
import { EventoPeligrosoInsert } from './components/evento-peligroso/evento-peligroso-insert/evento-peligroso-insert';
import { EducacionSalud } from './components/educacion-salud/educacion-salud';
import { EducacionSaludList } from './components/educacion-salud/educacion-salud-list/educacion-salud-list';
import { EducacionSaludInsert } from './components/educacion-salud/educacion-salud-insert/educacion-salud-insert';
import { Autenticador } from './components/autenticador/autenticador';
import { RolList } from './components/rol/rol-list/rol-list';
import { RolInsert } from './components/rol/rol-insert/rol-insert';
import { NotificacionesList } from './components/notificaciones/notificaciones-list/notificaciones-list';
import { NotificacionesInsert } from './components/notificaciones/notificaciones-insert/notificaciones-insert';
import { Rol } from './components/rol/rol';
import { Notificaciones } from './components/notificaciones/notificaciones';
import { Home } from './home/home';

export const routes: Routes = [

    {
        path: '',
        redirectTo: 'login',
        pathMatch: 'full',
    },
    {
        path: 'login',
        component: Autenticador,
    },
    {
        path:'Medicamentos',
        component:Medicamentos,
        children:[
            {path:'news',component:MedicamentosInsert},
            {path:'edits/:id',component:MedicamentosInsert},
            {path:'searchs',component:MedicamentosSearch},
        ],
    },
    {
        path:'CitaPresencial',
        component:CitaPresencial,
        children:[
            {path:'news',component:CitaPresencialInsert},
            {path:'edits/:id',component:CitaPresencialInsert},
            {path:'searchs',component:CitaPresencialSearch},
        ],
    },
    {
        path:'CitaMedica',
        component:CitaMedica,
        children:[
            {path: '', component: CitaMedicaList },
            {path:'news',component:CitaMedicaInsert},
            {path:'edits/:id',component:CitaMedicaInsert},
        ],
    },
    {
        path:'Usuario',
        component:Usuario,
        children:[
            {path: '', component: UsuarioList },
            {path:'news',component:UsuarioInsert},
            {path:'edits/:id',component:UsuarioInsert},

        ]
    },
    {
        path:'EventoPeligroso',
        component:EventoPeligroso,
        children:[
            {path: '', component: EventoPeligrosoList },
            {path:'news',component:EventoPeligrosoInsert},
            {path:'edits/:id',component:EventoPeligrosoInsert},

        ]
    },
    {
        path:'EducacionSalud',
        component:EducacionSalud,
        children:[
            {path: '', component: EducacionSaludList },
            {path:'news',component:EducacionSaludInsert},
            {path:'edits/:id',component:EducacionSaludInsert},

        ]
    },

    {
        path:'Rol',
        component:Rol,
        children:[
            {path: '', component: RolList },
            {path:'news',component:RolInsert},
            {path:'edits/:id',component:RolInsert},
        ]
    },

    {
        path:'Notificaciones',
        component:Notificaciones,
        children:[
            {path: '', component: NotificacionesList },
            {path:'news',component:NotificacionesInsert},
            {path:'edits/:id',component:NotificacionesInsert},
        ]
    },
    {
        path:'homes',
        component:Home,
    }
];

