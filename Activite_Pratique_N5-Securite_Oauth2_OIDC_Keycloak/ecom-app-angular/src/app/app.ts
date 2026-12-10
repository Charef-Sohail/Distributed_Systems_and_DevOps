import { Component, OnInit, signal } from '@angular/core';
import { KeycloakService } from 'keycloak-angular';
import { KeycloakProfile } from 'keycloak-js';

@Component({
  selector: 'app-root',
  templateUrl: './app.html',
  standalone: false,
  styleUrl: './app.css',
})
export class App implements OnInit {
  protected readonly title = signal('ecom-app-angular');

  profile = signal<KeycloakProfile | undefined>(undefined);
  isAdmin = signal(false);

  constructor(public keycloakService: KeycloakService) {}

  async ngOnInit() {
    if (this.keycloakService.isLoggedIn()) {
      this.isAdmin.set(this.keycloakService.getUserRoles().includes('ADMIN'));
      try {
        this.profile.set(await this.keycloakService.loadUserProfile());
      } catch (err) {
        console.error('Failed to load Keycloak profile', err);
      }
    }
  }

  async handleLogin() {
    await this.keycloakService.login({
      redirectUri: window.location.origin,
    });
  }

  handleLogout() {
    this.keycloakService.logout(window.location.origin);
  }
}
